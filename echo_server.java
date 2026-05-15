import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class echo_server {
    public static void main(String[] args) {
        int port = 8888;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("服务器等待连接");
            Socket clientSocket = serverSocket.accept();

            BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);、
            //按照这个方法改进之后，代码的可读性和速度都提升了非常多，但是带来了一个问题：手动书写的版本是有防御极大文本的熔断能力的，
            //但是在现在的版本我不知道怎么把这个能力加入进去，导致可能出现潜在安全漏洞。

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println("收到: " + line);

                writer.println(line);

                if ("bye".equalsIgnoreCase(line.trim())) {
                    break;
                }
            }
            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}