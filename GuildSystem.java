import java.io.*;
import java.util.ArrayList;

public class GuildSystem {

    public static void main(String[] args) {

        // ==========================
        // SKENARIO 1 : SAVE DATA
        // ==========================
        ArrayList<Member> daftarMember = new ArrayList<>();

        // Mengisi 3 data member secara manual
        daftarMember.add(new Member("G001", "Cilla"));
        daftarMember.add(new Member("G002", "Kristofer"));
        daftarMember.add(new Member("G003", "Sehun"));

        try (ObjectOutputStream objOut =
                     new ObjectOutputStream(
                             new FileOutputStream("guild_data.dat"))) {

            objOut.writeObject(daftarMember);

            System.out.println("Data guild berhasil disimpan!");

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan data.");
            e.printStackTrace();
        }

        // ==========================
        // SKENARIO 2 : LOAD DATA
        // ==========================
        try (ObjectInputStream objIn =
                     new ObjectInputStream(
                             new FileInputStream("guild_data.dat"))) {

            // Downcasting hasil readObject dari Object menjadi ArrayList<Member>
            @SuppressWarnings("unchecked")
            ArrayList<Member> hasilLoad =
                    (ArrayList<Member>) objIn.readObject();

            System.out.println("\n=== Data Member Guild ===");

            for (Member member : hasilLoad) {
                System.out.println("ID    : " + member.getId());
                System.out.println("Nama  : " + member.getNama());
                System.out.println("----------------------");
            }

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca data.");
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            System.out.println("Class Member tidak ditemukan.");
            e.printStackTrace();
        }
    }
}