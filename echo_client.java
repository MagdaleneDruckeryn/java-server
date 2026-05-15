import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class echo_client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 8888);

            InputStream input = socket.getInputStream();
            OutputStream output = socket.getOutputStream();

            Scanner scanner = new Scanner(System.in);
            byte[] buffer = new byte[65536];

            while (true) {
                String message = scanner.nextLine();
                String toSend = message + "\n";

                output.write(toSend.getBytes());//把字符串变成字节数组
                output.flush();

                int readLen = input.read(buffer);
                if (readLen == -1) break;

                String echoed = new String(buffer, 0, readLen).trim();//转回字符串，切割加上去的/n
                System.out.println("服务器回显: " + echoed);

                if ("bye".equalsIgnoreCase(message)) break;
            }
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}