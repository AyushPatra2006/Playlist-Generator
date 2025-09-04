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
// Piazza simplePlaylist() The student response helped solve the problem with the testers as well.
//
///////////////////////////////////////////////////////////////////////////////

import java.util.ArrayList;

/**
 * A class to test the functionality of the {@code Playlist} and {@code PlaylistGenerator} classes.
 * It includes tests for simple, permutation-based, and optimal playlist generation methods.
 */
public class PlaylistTester {
  /**
   * Tests the base cases for the simple playlist generator. Ensures that an empty song list and a
   * playlist already at max duration are handled correctly.
   *
   * @return true if all base cases pass, false otherwise
   */
  public static boolean simpleGeneratorBaseCaseTest() {
    boolean testCaseA = false;
    boolean testCaseB = false;
    boolean testCaseC = false;
    //Tests simplePlaylist() with an empty song list
    {
      ArrayList<Song> songs = new ArrayList<>();
      Playlist playlist = new Playlist();
      int maxDuration = 10;
      Playlist real = PlaylistGenerator.simplePlaylist(songs, playlist, maxDuration);
      if (real.equals(playlist)) {
        testCaseA = true;
      }
    }
    //Tests simplePlaylist() when existing playlist meets max duration
    {
      ArrayList<Song> songs = new ArrayList<>();
      Playlist playlist = new Playlist();
      int maxDuration = 10;
      Song fourMinSong = new Song("4minSong", "genre", 4);
      Song sixMinSong = new Song("6minSong", "genre", 6);
      playlist = playlist.addSong(fourMinSong);
      playlist = playlist.addSong(sixMinSong);
      Song newSong = new Song("newSong", "genre", 4);
      Song newNewSong = new Song("new new song", "angsty teen", 6);
      songs.add(newSong);
      songs.add(newNewSong);
      Playlist expected = new Playlist();
      expected = expected.addSong(fourMinSong);
      expected = expected.addSong(sixMinSong);
      Playlist real = PlaylistGenerator.simplePlaylist(songs, playlist, maxDuration);
      if (real.equals(expected)) {
        testCaseB = true;
      }
    }
    {
      ArrayList<Song> songs = new ArrayList<>();
      Playlist playlist = new Playlist();
      int maxDuration = 10;
      Song fourMinSong = new Song("4minSong", "genre", 4);
      Song sixMinSong = new Song("6minSong", "genre", 6);
      playlist = playlist.addSong(fourMinSong);
      playlist = playlist.addSong(sixMinSong);
      Song newSong = new Song("newSong", "genre", 4);
      Song newNewSong = new Song("new new song", "angsty teen", 6);
      Playlist expected = new Playlist();
      expected = expected.addSong(fourMinSong);
      expected = expected.addSong(sixMinSong);
      Playlist real = PlaylistGenerator.simplePlaylist(songs, playlist, maxDuration);
      if (real.equals(expected)) {
        testCaseC = true;
      }
    }

    if (testCaseA && testCaseB && testCaseC) {
      return true;
    }
    return false; // default return statement
  }

  /**
   * Tests the simple playlist generator with one song adding to a non-empty playlist. Ensures that
   * a song fitting within the duration limit is added, and one exceeding the limit is not added.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean simpleGeneratorOneStepTest() {
    boolean testCaseA = false;
    boolean testCaseB = false;
    //Tests simplePlaylist() when there is a song that fits
    {
      ArrayList<Song> songs = new ArrayList<>();
      Playlist playlist = new Playlist();
      int maxDuration = 14;
      Song fourMinSong = new Song("4minSong", "genre", 4);
      Song sixMinSong = new Song("6minSong", "genre", 6);
      playlist = playlist.addSong(fourMinSong);
      playlist = playlist.addSong(sixMinSong);
      Song newSong = new Song("newSong", "genre", 4);
      songs.add(newSong);

      Playlist expected = new Playlist();
      expected = expected.addSong(fourMinSong);
      expected = expected.addSong(sixMinSong);
      expected = expected.addSong(newSong);
      Playlist real = PlaylistGenerator.simplePlaylist(songs, playlist, maxDuration);

      if (real.equals(expected)) {
        testCaseA = true;
      }
    }
    //Tests simplePlaylist() when there is one song that does not fit
    {
      ArrayList<Song> songs = new ArrayList<>();
      Playlist playlist = new Playlist();
      int maxDuration = 11;
      Song fourMinSong = new Song("4minSong", "genre", 4);
      Song sixMinSong = new Song("6minSong", "genre", 6);
      playlist = playlist.addSong(fourMinSong);
      playlist = playlist.addSong(sixMinSong);
      Song newSong = new Song("newSong", "genre", 4);
      songs.add(newSong);

      Playlist expected = new Playlist();
      expected =expected.addSong(fourMinSong);
      expected = expected.addSong(sixMinSong);
      Playlist real = PlaylistGenerator.simplePlaylist(songs, playlist, maxDuration);

      if (real.equals(expected)) {
       testCaseB = true;
      }
    }
    if (testCaseA && testCaseB) {
       return true;
    }
    return false; // default return statement
  }

  /**
   * Tests the recursive functionality of the simple playlist generator. Ensures that multiple songs
   * are added without exceeding the duration limit.
   *
   * @return true if the recursive addition works correctly, false otherwise
   */
  public static boolean simpleGeneratorRecursiveTest() {
    //Tests simplePlaylist() when there are multiple songs in songs, ensuring correct recursive
    // addition
    ArrayList<Song> songs = new ArrayList<>();
    Playlist playlist = new Playlist();
    int maxDuration = 100;
    Song song1 = new Song("Ayush", "genre", 110);
    songs.add(song1);
    Song fourMinSong = new Song("4minSong", "genre", 4);
    Song sixMinSong = new Song("6minSong", "genre", 6);
    playlist = playlist.addSong(fourMinSong);
    playlist = playlist.addSong(sixMinSong);
    Song newSong = new Song("newSong", "genre", 4);
    songs.add(newSong);
    Song songsForDayz = new Song("hello", "", 12);
    Song finalSong = new Song("wooooooo", "", 2);
    songs.add(songsForDayz);
    songs.add(finalSong);

    Playlist expected = new Playlist();
    expected = expected.addSong(fourMinSong);
    expected = expected.addSong(sixMinSong);
    expected = expected.addSong(newSong);
    expected = expected.addSong(songsForDayz);
    expected = expected.addSong(finalSong);
    Playlist real = PlaylistGenerator.simplePlaylist(songs, playlist, maxDuration);
    ArrayList<Song> realSongs = real.getSongs();
    ArrayList<Song> expectedSongs = expected.getSongs();
    if(realSongs.size() != expectedSongs.size()){
      return false;
    }
    for(int i = 0; i< expectedSongs.size();i++){// for loop to check if the songs correct positions
      if(!realSongs.get(i).equals(expectedSongs.get(i))){
        return false;
      }
      if(realSongs.get(i).getDuration() != expectedSongs.get(i).getDuration()){
        return false;
      }
    }

    if(real.getTotalDuration() != expected.getTotalDuration()){
      return false;
    }
    if (!real.equals(expected)) {
      return false;
    }
    return true; // default return statement
  }

  /**
   * Tests the permutation generation method for song lists. Verifies that all permutations are
   * generated correctly. You may consider checking the size of results and the size of each
   * permutation in results.
   *
   * @return true if this tester verifies a correct functionality, false otherwise
   */
  public static boolean generatePermutationsTest() {
    boolean testCaseA = false;
    boolean testCaseB = false;
    // Test Case A: Tests generatePermutations() when songs is empty
    {
      ArrayList<Song> songs = new ArrayList<>();
      int index = 0;
      ArrayList<ArrayList<Song>> results = new ArrayList<>();
      ArrayList<ArrayList<Song>> expected = new ArrayList<>();
      PlaylistGenerator.generatePermutations(songs, index, results);
      if (results.equals(expected)) {
        testCaseA = true;
      }
    }
    // Test Case B: Tests generatePermutations() with a non-empty song list
    {
      ArrayList<Song> songs = new ArrayList<>();
      int index = 0;
      ArrayList<ArrayList<Song>> results = new ArrayList<>();
      Song fourMinSong = new Song("4minSong", "genre", 4);
      Song sixMinSong = new Song("6minSong", "genre", 6);
      songs.add(fourMinSong);
      songs.add(sixMinSong);
      ArrayList<ArrayList<Song>> expected = new ArrayList<>(results);
      ArrayList<Song> zero = new ArrayList<>();
      zero.add(fourMinSong);
      zero.add(sixMinSong);
      ArrayList<Song> one = new ArrayList<>();
      one.add(sixMinSong);
      one.add(fourMinSong);
      expected.add(zero);
      expected.add(one);
      PlaylistGenerator.generatePermutations(songs, index, results);
      if (results.equals(expected)) {
        testCaseB = true;
      }

    }
    if (testCaseA && testCaseB) {
      return true;
    }
    return false; // default return statement
  }

  /**
   * Tests the permutation-based playlist generation method. Ensures that multiple songs (at least
   * three) are permuted and the best playlist is selected without exceeding the maximum duration.
   *
   * @return true if the permutation-based playlist is generated correctly, false otherwise
   */
  public static boolean bestPermutationPlaylistRecursiveTest() {
    //Tests bestPermutationPlaylist with multiple songs, ensuring checked permutations
    ArrayList<Song> songs = new ArrayList<>();
    int maxDuration = 12;
    Song fourMinSong = new Song("4minSong", "genre", 4);
    Song sevenMinSong = new Song("7minSong", "genre", 7);
    Song threeMinSong = new Song("3minSong", "angry", 3);
    Song twoMinSong = new Song("2minSong", "angry", 2);

    songs.add(fourMinSong);
    songs.add(sevenMinSong);
    songs.add(threeMinSong);
    songs.add(twoMinSong);
    ArrayList<Song> expectedSongs = new ArrayList<>();
    expectedSongs.add(sevenMinSong);
    expectedSongs.add(threeMinSong);
    expectedSongs.add(twoMinSong);
    Playlist expected = PlaylistGenerator.simplePlaylist(expectedSongs, new Playlist(),
      maxDuration);
    Playlist real = PlaylistGenerator.bestPermutationPlaylist(songs, maxDuration);
    if (real.equals(expected)) {
      return true;
    }
    return false; // default return statement
  }

  /**
   * Tests the optimal playlist generation with base cases. Ensures correct handling of empty song
   * lists and playlists already at max duration.
   *
   * @return true if base cases are handled correctly, false otherwise
   */
  public static boolean optimalPlaylistBaseCaseTest() {
    boolean testCaseA = false;
    boolean testCaseB = false;
    //Tests optimalPlaylist() with an empty song list
    {
      ArrayList<Song> songs = new ArrayList<>();
      Playlist playlist = new Playlist();
      int maxDuration = 11;
      Playlist expected = new Playlist();
      Playlist real = PlaylistGenerator.optimalPlaylist(songs, playlist, maxDuration);
      if ( real.equals(expected)) {
        testCaseA = true;
      }
    }
    //tests optimalPlaylist() with a playlist already at its max duration
    ArrayList<Song> songs = new ArrayList<>();
    Playlist playlist = new Playlist();
    int maxDuration = 11;
    Song song = new Song("11", "angry", 11);
    playlist =playlist.addSong(song);
    Song addSong = new Song("11", "angry", 11);
    Playlist expected = new Playlist().addSong(addSong);
    Playlist real = PlaylistGenerator.optimalPlaylist(songs, playlist, maxDuration);
    if (real.equals(expected)) {
      testCaseB = true;
    }

    if (testCaseA && testCaseB) {
      return true;
    }
    return false; // default return statement
  }

  /**
   * Tests the optimal playlist generation method with one-step cases adding to a nonempty playlist.
   * Ensures that a song fitting within the maximum duration is added, and a song exceeding the
   * limit is not added.
   *
   * @return true if the optimal playlist handles one-step cases correctly, false otherwise
   */
  public static boolean optimalPlaylistOneStepTest() {
    boolean testCaseA = false;
    boolean testCaseB = false;
    //Tests optimalPlaylist() with one song that fits
    {
      ArrayList<Song> songs = new ArrayList<>();
      Song song = new Song("11", "angry", 11);
      Playlist playlist = new Playlist().addSong(song);
      int maxDuration = 15;
      Song addSong = new Song("11", "angry", 11);
      Song newSong = new Song("3", "country", 3);
      songs.add(newSong);
      Playlist expected = new Playlist().addSong(addSong).addSong(newSong);
      Playlist real = PlaylistGenerator.optimalPlaylist(songs, playlist, maxDuration);
      if (real.equals(expected)) {
        testCaseA = true;
      }
    }
    //Tests optimalPlaylist() with one song that does not fit

    {
      ArrayList<Song> songs = new ArrayList<>();
      Song song = new Song("11", "angry", 11);
      Playlist playlist = new Playlist().addSong(song);
      int maxDuration = 15;
      Song addSong = new Song("11", "angry", 11);
      Song newSong = new Song("6", "country", 6);
      songs.add(newSong);
      Playlist expected = new Playlist().addSong(addSong);
      Playlist real = PlaylistGenerator.optimalPlaylist(songs, playlist, maxDuration);
      if (real.equals(expected)) {
        testCaseB = true;
      }
    }
    if (testCaseA && testCaseB) {
      return true;
    }
    return false; // default return statement
  }


  /**
   * Tests the optimal playlist generation method with multiple songs. Ensures that recursive
   * backtracking selects the best playlist without exceeding the maximum duration.
   *
   * @return true if the optimal playlist is generated correctly, false otherwise
   */
  public static boolean optimalPlaylistRecursiveTest() {
    //Tests     //Tests optimalPlaylist() with multiple songs, ensuring checked permutations
    ArrayList<Song> songs = new ArrayList<>();
    int maxDuration = 12;
    Song fourMinSong = new Song("4minSong", "genre", 4);
    Song sevenMinSong = new Song("7minSong", "genre", 7);
    Song threeMinSong = new Song("3minSong", "angry", 3);
    Song twoMinSong = new Song("2minSong", "angry", 2);

    songs.add(fourMinSong);
    songs.add(sevenMinSong);
    songs.add(threeMinSong);
    songs.add(twoMinSong);
    ArrayList<Song> expectedSongs = new ArrayList<>();
    expectedSongs.add(sevenMinSong);
    expectedSongs.add(threeMinSong);
    expectedSongs.add(twoMinSong);
    Playlist expected = PlaylistGenerator.simplePlaylist(expectedSongs, new Playlist(),
      maxDuration);
    Playlist real = PlaylistGenerator.optimalPlaylist(songs,new Playlist(), maxDuration);
    if (real.equals(expected)) {
      return true;
    }
    return false; // default return statement
  }

  /**
   * The main method runs all test cases for the playlist generator.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "simpleGeneratorBaseCaseTest: " + (simpleGeneratorBaseCaseTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "simpleGeneratorOneStepTest: " + (simpleGeneratorOneStepTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "simpleGeneratorRecursiveTest: " + (simpleGeneratorRecursiveTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "generatePermutationsTest: " + (generatePermutationsTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println("bestPermutationPlaylistRecursiveTest: " + (bestPermutationPlaylistRecursiveTest() ?
      "Pass" :
      "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "optimalPlaylistBaseCaseTest: " + (optimalPlaylistBaseCaseTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "optimalPlaylistOneStepTest: " + (optimalPlaylistOneStepTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
    System.out.println(
      "optimalPlaylistRecursiveTest: " + (optimalPlaylistRecursiveTest() ? "Pass" : "Failed!"));
    System.out.println("-----------------------------------------------------------");
  }


}