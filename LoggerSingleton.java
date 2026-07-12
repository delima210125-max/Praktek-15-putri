public class LoggerSingleton {

    // Membuat satu-satunya objek LoggerSingleton
    private static LoggerSingleton instance;

    // Constructor dibuat private agar tidak bisa dibuat objek dengan new
    private LoggerSingleton() {

    }

    // Method untuk mengambil satu-satunya objek LoggerSingleton
    public static LoggerSingleton getInstance() {

        if (instance == null) {
            instance = new LoggerSingleton();
        }

        return instance;
    }

    // Method untuk mencatat log server
    public void catat(String event) {
        System.out.println("LOG SERVER : " + event);
    }

}