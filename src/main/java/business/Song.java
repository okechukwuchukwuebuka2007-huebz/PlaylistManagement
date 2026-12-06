package business;

import java.util.Arrays;
import java.util.Objects;

public class Song {
    private String title;
    private String artist;
    private String album;
    private double rating;
    private String genre;
    private String [] tags;
    private int tagCount;

    public Song(String title, String artist, String album, double rating, String genre, String[] tags) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.rating = rating;
        this.genre = genre;
        this.tags = tags;
        this.tagCount = tags.length;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }



    public void setAlbum(String album) {
        this.album = album;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String[] getTags() {
        return tags;
    }

    public int getNumTags() {
        return tagCount;
    }

    // You may not add the setTags method

    public int getTagCount() {
        return tagCount;
    }

    public void setTagCount(int tagCount) {
        this.tagCount = tagCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return Objects.equals(title, song.title) && Objects.equals(artist, song.artist) && Objects.equals(album, song.album);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist, album);
    }

    @Override
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", album='" + album + '\'' +
                ", rating=" + rating +
                ", genre='" + genre + '\'' +
                ", tags=" + Arrays.toString(tags) +
                ", tagCount=" + tagCount +
                '}';
    }
    /**
     *Adds a tag to the collection while maintaining alphabetical order
     * (case-insensitive). If the tag already exists in the collection,
     * the tag is not added.
     *
     * <p>The new tag is inserted at the appropriate position to keep the
     * tags array sorted in ascending alphabetical order. Existing elements
     * are shifted to the right as needed.</p>
     *
     * @param tag the tag to add
     * @return {@code true} if the tag was successfully added;
     *         {@code false} if the tag already exists in the collection
     */





    public boolean addTag(String tag) {
        if (containsTag(tag)) {
            return false;
        }

        int insertPos = 0;

        while (insertPos < tagCount &&
                tags[insertPos].compareToIgnoreCase(tag) < 0) {
            insertPos++;
        }

        // Shift elements right
        for (int i = tagCount; i > insertPos; i--) {
            tags[i] = tags[i - 1];
        }

        tags[insertPos] = tag;
        tagCount++;

        return true;
    }
    /**
     * Removes a tag from the collection if it exists.
     *
     * <p>The search for the tag is case-insensitive. When a matching tag
     * is found, all subsequent elements are shifted one position to the
     * left to fill the gap, and the last array position is set to
     * {@code null}. The total number of tags is then decreased by one.</p>
     *
     * @param tag the tag to remove
     * @return {@code true} if the tag was found and removed;
     *         {@code false} if the tag does not exist in the collection
     */



    public boolean removeTag(String tag){
       int index = -1;

       for (int i = 0; i < tagCount; i++){
           if (tags[i].equalsIgnoreCase(tag)){
               index = i;
               break;
           }
       }
      if (index == -1){
          return false;
      }
for (int i = index; i < tagCount - 1; i++){
    tags[i] = tags[i + 1];
}
tags[tagCount - 1] = null;
tagCount--;
return true;
    }
    /**
     *
     *
     *
     *
     *
     *
     */
    public boolean containsTag(String tag){
        // todo: ADD containsTag() LOGIC
        // Should implement binary search
        int low = 0;
        int high = tagCount - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            int result = tags[mid].compareToIgnoreCase(tag);

            if (result == 0) {
                return true;
            } else if (result < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return false;
    }
    /**
     *
     *
     *
     *
     *
     *
     */
    public String format(){
        // todo: ADD format() LOGIC
        return "Title: " + title +
                "\nArtist: " + artist +
                "\nAlbum: " + album +
                "\nRating: " + rating +
                "\nGenre: " + genre +
                "\nTags: " + Arrays.toString(tags);
    }
}
