import java.util.*;  // Wajib untuk List, Set, Map

public class GuildSystem {
    public static void main(String[] args) {
        // Implementasi Set (mencegah ID dobel)
        HashSet<String> registeredID = new HashSet<>();
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // duplikat, tidak akan ditambahkan

        // Implementasi List (history login)
        ArrayList<String> loginHistory = new ArrayList<>();
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // Implementasi Map (database cepat)
        HashMap<String, String> memberJob = new HashMap<>();
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // Output
        System.out.println("Jumlah registeredID: " + registeredID.size()); 
        // Harus terbukti hanya 2, bukan 3

        System.out.println("Login History:");
        for (String log : loginHistory) {
            System.out.println(log);
        }

        // Mengambil data Job dari ID "A02"
        String job = memberJob.get("A02"); 
        // Komentar wajib: method get() digunakan untuk mengambil Value dari sebuah Key secara instan
        System.out.println("Job untuk A02: " + job);
    }
}
