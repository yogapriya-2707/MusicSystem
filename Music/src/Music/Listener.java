package Music;

public class Listener extends BaseFunctionalities implements ListenerInterface{
    private String accountType;
    private int songs;

    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public int getSongs() {
        return songs;
    }
    public void setSongs(int songs) {
        this.songs = songs;
    }
}