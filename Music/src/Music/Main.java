package Music;

public class Main {

    public static void main(String args[]) {

        Listener listener1 = new Listener();
        FreeAccount free = new FreeAccount();
        System.out.println("LISTENER 1 : FREE");
        listener1.setPlaylistId(101);
        listener1.setAccountType("FREE");
        listener1.setSongs(5);
        free.setPlaylistId(listener1.getPlaylistId());
        free.playSong(listener1.getSongs());
        free.showAds();

        System.out.println("LISTENER 2 : PREMIUM");
        Listener listener2 = new Listener();
        PremiumAccount premium = new PremiumAccount();
        listener2.setPlaylistId(202);
        listener2.setAccountType("PREMIUM");
        listener2.setSongs(10);
        premium.setPlaylistId(listener2.getPlaylistId());
        premium.playSong(listener2.getSongs());
        premium.skipUnlimited();
    }
}