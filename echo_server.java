import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class echo_server {

    private static final int BUFFER_SIZE = 65536;

    public static void main(String[] args) {
        int port = 8888;
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            Socket clientSocket = serverSocket.accept();

            InputStream input = clientSocket.getInputStream();
            OutputStream output = clientSocket.getOutputStream();

            byte[] buffer = new byte[BUFFER_SIZE];
            int bufferLen = 0;

            while (true) {

                int readLen = input.read(buffer, bufferLen, buffer.length - bufferLen);
                if (readLen == -1) break;

                bufferLen += readLen;

                if (bufferLen >= buffer.length) {
                    System.out.println("数据太大，已熔断");
                    clientSocket.close();
                    return;
                }
                
                while (bufferLen > 0) {
                    int end = -1;
                    for (int i = 0; i < bufferLen; i++) {
                        if (buffer[i] == '\n') {
                            end = i;
                            break;
                        }
                    }

                    if (end != -1) {
                        String received = new String(buffer, 0, end);

                        output.write(buffer, 0, end + 1);
                        output.flush();


                        if ("bye".equalsIgnoreCase(received.trim())) {
                            clientSocket.close();
                            serverSocket.close();
                            return;
                        }

                        int remaining = bufferLen - (end + 1);

                        System.arraycopy(buffer, end + 1, buffer, 0, remaining);
                        bufferLen = remaining;

                    } else {
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}