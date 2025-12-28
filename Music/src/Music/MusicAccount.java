package Music;

public abstract class MusicAccount extends BaseFunctionalities implements MusicAccountInterface {
    public void playSong(int songs) {
        int duration = songs * 3;
        setDuration(duration);
        System.out.println("Song Playing");
        System.out.println("Duration: ");
        System.out.println(duration);
    }

    public void stopSong() {
        System.out.println("Song Stopped");
    }
}