public class MainGuild {

    public static void main(String[] args) {

        // Membuat Guild Board
        GuildBoard board = new GuildBoard();

        // Membuat 3 Hero
        Hero hero1 = new Hero("Arthur");
        Hero hero2 = new Hero("Lancelot");
        Hero hero3 = new Hero("Merlin");

        // Menambahkan Hero ke Guild
        board.addMember(hero1);
        board.addMember(hero2);
        board.addMember(hero3);

        // Menerbitkan misi baru
        board.terbitkanMisi("Kalahkan Naga Merah");

    }

}
