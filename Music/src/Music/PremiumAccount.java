package Music;

public class PremiumAccount extends MusicAccount implements PremiumAccountInterface  {

    public void skipUnlimited() {
        System.out.println("Unlimited Skips Enabled");
    }

}