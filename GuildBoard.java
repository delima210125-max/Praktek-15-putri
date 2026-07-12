import java.util.ArrayList;
import java.util.List;

public class GuildBoard {

    // Menyimpan semua Hero yang tergabung dalam Guild
    private List<GuildMember> daftarMember = new ArrayList<>();

    // Menambahkan Hero ke dalam Guild
    public void addMember(GuildMember m) {
        daftarMember.add(m);
    }

    // Menerbitkan misi baru
    public void terbitkanMisi(String namaMisi) {

        // Memanggil LoggerSingleton agar semua pencatatan log
        // menggunakan satu objek logger yang sama (Singleton).
        LoggerSingleton.getInstance().catat("Misi baru diterbitkan: " + namaMisi);

        // Mengirim notifikasi ke seluruh Hero yang terdaftar
        for (GuildMember m : daftarMember) {
            m.terimaMisi(namaMisi);
        }

    }

}
