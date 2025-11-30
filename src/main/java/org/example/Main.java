import org.example.Decrypter;
import org.example.Encrypter;

public static void main(String[] args) {
    try{
        Encrypter.encrypt("dados_sensiveis.csv",
                "dados_encriptados.aes");
    } catch (Exception e) {
        IO.println("Error while trying to encrypt file " + e);
    }

    try {
        Decrypter.decrypt("dados_encriptados.aes",
                "dados_decriptados.csv");
    }catch (Exception e) {
        IO.println("Error while trying to encrypt file " + e);
    }
}
