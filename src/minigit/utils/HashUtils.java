package minigit.utils;

import javax.xml.crypto.NoSuchMechanismException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtils {
    public static String sha256(byte[] data) {
        try {

            MessageDigest digest = MessageDigest.getInstance( "SHA-256");
            byte[] hash = digest.digest(data);
            StringBuilder result = new StringBuilder();
            for(byte b : hash) {
             result.append(String.format("%02x",b & 0xff));
            }
            return result.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not avalable", e);
        }

    }
}
