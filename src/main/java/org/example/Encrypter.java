package org.example;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.SecureRandom;

public class Encrypter {

    public static void encrypt(
            String inputFile,
            String outputPath
    ) throws Exception{
        // (16 bytes = 128 bits)
        byte[] keyBytes = new byte[] {
                0x01, 0x23, 0x45, 0x67,
                0x11, 0x22, 0x33, 0x44,
                0x55, 0x66, 0x77, 0x21,
                0x10, 0x20, 0x30, 0x40
        };

        SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");

        byte[] plainText = Files.readAllBytes(Paths.get(inputFile));

        byte[] iv  = new byte[16];

        new SecureRandom().nextBytes(iv);

        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);

        byte[] encryptedText = cipher.doFinal(plainText);


        byte[] output = new byte[iv.length + encryptedText.length];
        System.arraycopy(iv, 0, output, 0, iv.length);
        System.arraycopy(encryptedText, 0, output, iv.length, encryptedText.length);

        Files.write(Paths.get(outputPath), output);

        System.out.println("Arquivo encriptado com sucesso: " + outputPath);

    }
}
