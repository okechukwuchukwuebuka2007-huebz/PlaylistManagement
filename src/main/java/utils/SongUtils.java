package utils;

import business.Song;

/**
 *
 * @author Ebuka
 */
public class SongUtils {
    /**
     * Returns every song containing the requested tag (case-insensitive).
     * Use a linear scan and Song.containsTag(); return an empty array if none match.
     */
    public static Song[] searchByTag(Song[] songs, String tag) {

        // Should implement linear search, but not for a single result
        int count = 0;
        for (Song s : songs) if (s != null && s.containsTag(tag)) count++;
        Song[] found = new Song[count];
        for (int i = 0, j = 0; i < songs.length; i++)
            if (songs[i] != null && songs[i].containsTag(tag)) found[j++] = songs[i];
        return found;

    }

    /**
     * Binary-searches a song array already sorted by title (case-insensitive).
     * Returns the matching Song, or null if not found.
     */
    /**
     * Binary-searches songs sorted by title, ignoring case.
     *
     * @param songs     songs sorted by title
     * @param songTitle title to search for
     * @return the matching song, or {@code null} if not found
     */
    public static Song searchBySongTitle(Song[] songs, String songTitle) {
        int low = 0;
        int high = songs.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int comparison =
                    songs[mid].getTitle().compareToIgnoreCase(songTitle);

            if (comparison == 0) {
                return songs[mid];
            } else if (comparison < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }

    /**
     * Finds the song with the highest rating.
     * If multiple songs share the highest rating, returns the first one.
     *
     * @param songs the songs to search
     * @return the highest-rated song, or {@code null} if the array is empty
     */
    public static Song findMostPopular(Song[] songs) {
        if (songs.length == 0) {
            return null;
        }

        Song best = songs[0];
        for (Song song : songs) {
            if (song.getRating() > best.getRating()) {
                best = song;
            }
        }
        return best;
    }

    /**
     * Sorts the songs in ascending alphabetical order by title,
     * ignoring case, using bubble sort.
     *
     * @param songs the songs to sort
     */
    public static void sortSongsBySongTitle(Song[] songs) {
        for (int end = songs.length - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (songs[i].getTitle()
                        .compareToIgnoreCase(songs[i + 1].getTitle()) > 0) {
                    Song temp = songs[i];
                    songs[i] = songs[i + 1];
                    songs[i + 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts songs by number of tags, from most to fewest, using selection sort.
     *
     * @param songs the songs to sort
     */
    public static void sortSongsByNumTags(Song[] songs) {
        for (int i = 0; i < songs.length - 1; i++) {
            int mostTagsIndex = i;

            for (int j = i + 1; j < songs.length; j++) {
                if (songs[j].getNumTags() > songs[mostTagsIndex].getNumTags()) {
                    mostTagsIndex = j;
                }
            }

            Song temp = songs[i];
            songs[i] = songs[mostTagsIndex];
            songs[mostTagsIndex] = temp;
        }
    }

    /**
     * Finds the candidate tag found in the greatest number of songs.
     * Comparisons ignore case; ties go to the last candidate.
     *
     * @param songs         the songs to search
     * @param candidateTags the tags to check
     * @return the most common candidate tag, or {@code null} if none are found
     */
    public static String findMostCommonTag(Song[] songs, String[] candidateTags) {
        String mostCommon = null;
        int highestCount = 0;

        for (String candidate : candidateTags) {
            int count = 0;

            for (Song song : songs) {
                if (song != null && song.containsTag(candidate)) {
                    count++;
                }
            }


            if (count > 0 && count >= highestCount) {
                highestCount = count;
                mostCommon = candidate;
            }
        }

        return mostCommon;
    }
}