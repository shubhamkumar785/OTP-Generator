import java.util.Random;

public class OTP {
    public static void main(String[] args) {
        Random rnd = new Random();

        String otp = "";
        for (int i = 0; i < 4; i++) {
            otp += rnd.nextInt(0, 9);
        }
        System.out.print("OTP: " + otp);
    }
}