
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public void run() {
        int port = 8010;
        try (ServerSocket socket = new ServerSocket(port)) {
            socket.setSoTimeout(10000);
            while (true) {
                try {
                    System.out.println("Server is listening on port " + port);
                    Socket acceptedConnection = socket.accept();
                    System.out.println("Connection accepted from client " + acceptedConnection.getRemoteSocketAddress());
                    
                    PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true); // Auto-flush enabled
                    BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
                    
                    toClient.println("Hello from the server");
                    //closing all connections
                    toClient.close();
                    fromClient.close();
                    socket.close();
                } catch (IOException ex) {
                    System.err.println("Error handling client connection: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        } catch (IOException ex) {
            System.err.println("Server failed to start: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try{
            server.run();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}