public class SpotifyPlayer {
    public static void main(String[] args){

        playSong("My Shot by Hamilton"); // Calling the song method

        pauseSong(); // Pausing the song method

        int totalSeconds = getSongLength(5, 33); // integer to get the total length in seconds

        System.out.println("The song length  in seconds is: " + totalSeconds);
    }

    //Creating a inner block to display to the user the name of the song

    public static void playSong(String songName) {
        System.out.println("Now Playing: " + songName);
    }

    //Creating a inner block to display to the user the song is paused

    public static void pauseSong() {
        System.out.println("Song Pause");
    }

    //Creating a method to convert to display the length in seconds

    public static int getSongLength(int minutes, int seconds){
        return (minutes * 60) + seconds;
    }
}
