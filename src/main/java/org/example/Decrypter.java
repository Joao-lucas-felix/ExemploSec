package org.example;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Decrypter {

    public static void decrypt(
            String inputFilePath,
            String outputFilePath
    ) throws Exception {
        // Mesa chave do encriptador
        byte[] keyBytes = new byte[] {
                0x01, 0x23, 0x45, 0x67,
                0x11, 0x22, 0x33, 0x44,
                0x55, 0x66, 0x77, 0x21,
                0x10, 0x20, 0x30, 0x40
        };
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
        byte[] fileBytes = Files.readAllBytes(Paths.get(inputFilePath));

        byte[] iv = new byte[16];
        byte[] encrypted = new byte[fileBytes.length - 16];

        System.arraycopy(fileBytes, 0, iv, 0, 16);
        System.arraycopy(fileBytes, 16, encrypted, 0, encrypted.length);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv));
        byte[] decrypted = cipher.doFinal(encrypted);

        Files.write(Paths.get(outputFilePath), decrypted);

        System.out.println("Arquivo desencriptado com sucesso: " + outputFilePath);
    }
}
