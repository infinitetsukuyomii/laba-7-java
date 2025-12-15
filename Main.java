package Laboratory_7;

public class Main {
    public static void main(String[] args) {
        HttpClient client1 = new HttpClient.Builder()
                .setUrl("https://example.com/api/users")
                .setMethod("GET")
                .setTimeout(3000)
                .build();

        HttpClient client2 = new HttpClient.Builder()
                .setUrl("https://example.com/api/login")
                .setMethod("POST")
                .addHeader("Content-Type", "application/json")
                .setBody("{\"username\":\"admin\",\"password\":\"1234\"}")
                .setTimeout(7000)
                .build();

        HttpClient client3 = new HttpClient.Builder()
                .setUrl("https://example.com/api/data")
                .addHeader("Authorization", "Bearer TOKEN123")
                .build();

        System.out.println(client1);
        System.out.println(client2);
        System.out.println(client3);
    }
}