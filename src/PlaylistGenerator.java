//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Playlist Tester
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer: Mouna Kacem
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:    Ian Joseph Koo Fleuchaus
// Partner Email:   ifleuchaus@wisc.edu
// Partner Lecturer's Name: Mouna Kacem
//
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Piazza simplePlaylist() The student response helped solve the problem of the simplePlaylist()
// method.
//
///////////////////////////////////////////////////////////////////////////////

import java.util.ArrayList;
// No additional imports are allowed


/**
 * A utility class for generating playlists based on different strategies. This class provides
 * methods to generate playlists using simple, permutation-based, and optimal backtracking
 * approaches.
 */
public class PlaylistGenerator {

  /**
   * RECURSIVE method: Generates a simple playlist by adding the first available songs until the
   * maximum duration is reached.
   *
   * @param songs       the list of available songs
   * @param playlist    the current playlist being generated
   * @param maxDuration the maximum allowed duration for the playlist
   * @return a playlist containing songs that fit within the specified duration
   */
  public static Playlist simplePlaylist(ArrayList<Song> songs, Playlist playlist, int maxDuration) {
    if( songs.isEmpty()|| playlist.getTotalDuration() >= maxDuration){
      return playlist;
    }
    Song current = songs.get(0);
    if(songs.size()>1) {
      ArrayList<Song> remainingSongs = new ArrayList<>(songs.subList(1, songs.size()));
      if (playlist.canAddSong(current, maxDuration)) {
        playlist = playlist.addSong(current);
      }
      return simplePlaylist(remainingSongs, playlist, maxDuration);
    }else{
      if (playlist.canAddSong(current, maxDuration)) {
        playlist = playlist.addSong(current);
      }
      return playlist;
    }// default return statement
  }

  /**
   * RECURSIVE method: Generates all permutations of the given song list.
   *
   * @param songs  the list of songs to permute
   * @param index  the current index for generating permutations
   * @param result the list to store ALL the generated permutations
   */
  public static void generatePermutations(ArrayList<Song> songs, int index,
      ArrayList<ArrayList<Song>> result) {
    if(!songs.isEmpty()) {
      if (index == songs.size()) {
        result.add(new ArrayList<>(songs));
        return;
      }
      for (int i = index; i < songs.size(); i++) {
        // Swap elements manually without creating a new method
        Song temp = songs.get(index);
        songs.set(index, songs.get(i));
        songs.set(i, temp);

        generatePermutations(songs, index + 1, result);

        // Swap back to restore the original order
        temp = songs.get(index);
        songs.set(index, songs.get(i));
        songs.set(i, temp);
      }
    }
  }

  /**
   * Generates the best possible playlist by evaluating all permutations of the song list. It
   * selects the permutation that maximizes the total playlist duration without exceeding the
   * limit.
   *
   * @param songs       the list of available songs
   * @param maxDuration the maximum allowed duration for the playlist
   * @return the best possible playlist based on all song permutations
   */
  public static Playlist bestPermutationPlaylist(ArrayList<Song> songs, int maxDuration) {
    // TODO implement this method
    // [HINT] Use generatePermutations() and simplePlaylist() methods to implement this behavior
    // Arraylist to store all the possible permutations
    ArrayList <ArrayList<Song>> permutationCombination = new ArrayList<>();
    generatePermutations(songs,0,permutationCombination);
    Playlist bestPlaylist = null;
    int bestDuration = 0;

    // convert all the different permutations into playlists
    for(ArrayList<Song> songCombination : permutationCombination){
      Playlist tempPlaylist = simplePlaylist(songCombination, new Playlist(), maxDuration);
      int tempDuration = tempPlaylist.getTotalDuration();

      // Select the best playlist that does not exceed maxDuration and has the highest duration
      if (tempDuration <= maxDuration && tempDuration > bestDuration) {
        bestPlaylist = tempPlaylist;
        bestDuration = tempDuration;
      }
    }


    return bestPlaylist; // default return statement
  }


  /**
   * RECURSIVE method: Generates an optimal playlist using a backtracking approach to maximize the
   * total duration while staying within the maximum allowed duration.
   *
   * @param songs       the list of available songs
   * @param playlist    the current playlist being generated
   * @param maxDuration the maximum allowed duration for the playlist
   * @return the optimal playlist with the maximum possible duration based on the backtracking
   * approach
   */
  public static Playlist optimalPlaylist(ArrayList<Song> songs, Playlist playlist,
      int maxDuration) {
    // TODO implement this method recursively
    // This method MUST NOT use any loop

    if(songs.isEmpty()){
      return playlist;
    }

    Song firstSong = songs.get(0);
    ArrayList<Song> remainingSongs = new ArrayList<>(songs.subList(1, songs.size()));

    // Option 1: Exclude the first song and process the rest
    Playlist bestPlaylist = optimalPlaylist(remainingSongs, playlist, maxDuration);

    // Option 2: Include the first song if it does not exceed maxDuration
    if (playlist.getTotalDuration() + firstSong.getDuration() <= maxDuration) {
      Playlist newPlaylist = playlist; // Copy playlist
      newPlaylist = newPlaylist.addSong(firstSong);

      // Recursively process the remaining songs
      Playlist includingFirst = optimalPlaylist(remainingSongs, newPlaylist, maxDuration);

      // Choose the better playlist
      if (includingFirst.getTotalDuration() > bestPlaylist.getTotalDuration()) {
        bestPlaylist = includingFirst;
      }
    }


    return bestPlaylist; // default return statement
  }


}
