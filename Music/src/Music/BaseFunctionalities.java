package Music;

public abstract class BaseFunctionalities implements BaseFunctionalitiesInterface {
    private int playlistId;
    private int duration;

    public int getPlaylistId() {
        return playlistId;
    }
    public void setPlaylistId(int playlistId) {
        this.playlistId = playlistId;
    }

    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
}