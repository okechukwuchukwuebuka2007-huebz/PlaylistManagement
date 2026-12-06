package app;

import business.Song;
import utils.SongFileUtils;
import utils.SongUtils;
import java.util.Scanner;

/**
 * Playlist management console application.
 * Complete the menu actions to meet the requirements in the CA7 brief.
 */
public class  PlaylistApplication {
    /**
     * Reads the supplied song file and runs the playlist menu.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Song[] songs = SongFileUtils.readSongFile("sampleSongInput.txt");
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = input.nextLine();
            switch (choice) {
                case "1":
                    // Student A: display all songs using Song.format().
                    displaySongs(songs);
                    break;

                case "2":
                    // Sort songs alphabetically by title and display them
                    SongUtils.sortSongsBySongTitle(songs);
                    displaySongs(songs);
                    break;
                case "3":
                    // Sort songs by number of tags and display them
                    SongUtils.sortSongsByNumTags(songs);
                    displaySongs(songs);
                    break;


                case "4":
                    // Student A: search for songs with a specified tag and display matches.
                    System.out.print("Enter a tag: ");
                    Song[] matches = SongUtils.searchByTag(songs, input.nextLine());
                    displaySongs(matches);

                case "5":
                    // Sort songs by title and search for a specific song
                    System.out.print("Enter the song title: ");
                    String titleToSearch = input.nextLine();

                    SongUtils.sortSongsBySongTitle(songs);

                    Song foundSong =
                            SongUtils.searchBySongTitle(songs, titleToSearch);

                    if (foundSong == null) {
                        System.out.println("Song not found.");
                    } else {
                        System.out.println(foundSong.format());
                    }
                    break;
                case "6":
                    // Student A: select a song and add a tag.
                    System.out.print("Enter the song title: ");
                    String titleToEdit = input.nextLine();

                    SongUtils.sortSongsBySongTitle(songs);
                    Song songToEdit = SongUtils.searchBySongTitle(songs, titleToEdit);

                    if (songToEdit == null) {
                        System.out.println("Song not found.");
                    } else {
                        System.out.print("Enter the tag to add: ");
                        String tagToAdd = input.nextLine();
                        songToEdit.addTag(tagToAdd);
                        System.out.println("Tag added.");
                        System.out.println(songToEdit.format());
                    }
                    break;
                case "7":
                    // Student B: Search for a song by title and remove a specified tag if it exists.
                    System.out.print("Enter the song title: ");
                    String titleToEdit2 = input.nextLine();

                    SongUtils.sortSongsBySongTitle(songs);
                    Song songToEdit2 =
                            SongUtils.searchBySongTitle(songs, titleToEdit2);

                    if (songToEdit2 == null) {
                        System.out.println("Song not found.");
                    } else {
                        System.out.print("Enter the tag to remove: ");
                        String tagToRemove = input.nextLine();

                        if (songToEdit2.removeTag(tagToRemove)) {
                            System.out.println("Tag removed.");
                            System.out.println(songToEdit2.format());
                        } else {
                            System.out.println("Tag not found.");
                        }
                    }
                    break;
                case "8":
                    // Student A: find and display the most popular song.

                    Song popularSong = SongUtils.findMostPopular(songs);

                    if (popularSong == null) {
                        System.out.println("There are no songs.");
                    } else {
                        System.out.println("Most popular song:");
                        System.out.println(popularSong.format());
                    }
                    break;
                case "9":
                    // Find the candidate tag that appears in the most songs
                    System.out.print("Enter candidate tags separated by commas: ");
                    String[] candidateTags = input.nextLine().split(",");

                    String mostCommonTag =
                            SongUtils.findMostCommonTag(songs, candidateTags);

                    if (mostCommonTag == null) {
                        System.out.println("No matching tags found.");
                    } else {
                        System.out.println("Most common tag: " + mostCommonTag);
                    }
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Please enter a valid option.");
            }
        }
        input.close();
    }
    /**
     * Displays each song using its format method.
     *
     * @param songs the songs to display
     */
    private static void displaySongs(Song[] songs) {
        if (songs.length == 0) {
            System.out.println("No songs found.");
            return;
        }

        for (Song song : songs) {
            System.out.println(song.format());
            System.out.println();
        }
    }
    /** Displays the playlist menu. */
    private static void displayMenu() {
        System.out.println("\nPlaylist Management");
        System.out.println("1) Display all songs");
        System.out.println("2) Sort songs by title");
        System.out.println("3) Sort songs by number of tags");
        System.out.println("4) Search for songs by tag");
        System.out.println("5) Search for a song by title");
        System.out.println("6) Add a tag to a song");
        System.out.println("7) Remove a tag from a song");
        System.out.println("8) Find the most popular song");
        System.out.println("9) Find the most common candidate tag");
        System.out.println("0) Exit");
        System.out.print("Select an option: ");
    }
}
