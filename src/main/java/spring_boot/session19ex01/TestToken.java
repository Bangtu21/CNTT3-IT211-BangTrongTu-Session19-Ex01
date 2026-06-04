package spring_boot.session19ex01;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class TestToken {
    public static void main(String[] args) {

        long expirationMs = TimeUnit.MINUTES.toMillis(15);

        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationMs);

        System.out.println("Created at : " + now);
        System.out.println("Expires at : " + expiryDate);
        System.out.println("Difference : " + expirationMs + " ms");

        System.out.println("Difference in minutes: " + (expirationMs / 1000 / 60));
    }
}
