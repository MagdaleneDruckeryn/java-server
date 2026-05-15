import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class echo_client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("127.0.0.1", 8888);
             Scanner console = new Scanner(System.in)) {

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            //不用手动getbyte了，代码可读性提高不少

            while (true) {
                System.out.print("请输入消息: ");
                String message = console.nextLine();

                writer.println(message);

                String echoed = reader.readLine();// 也不需要trim了
                System.out.println("服务器回显: " + echoed);

                if ("bye".equalsIgnoreCase(message)) {
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}