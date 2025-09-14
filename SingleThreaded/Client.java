
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    public void run() {
        int port = 8010;
        try {
            InetAddress address = InetAddress.getByName("localhost"); // Corrected syntax
            try (Socket socket = new Socket(address, port);
                 PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true); // Auto-flush enabled
                 BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                // Send a message to the server
                toSocket.println("Hello from the client");

                // Read the server's response
                String line = fromSocket.readLine();
                System.out.println("Response from the server: " + line);
                //close all connections
                toSocket.close();
                fromSocket.close();
                socket.close();
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            Client client = new Client();
            client.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}