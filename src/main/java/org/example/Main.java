package org.example;

import com.sun.net.httpserver.Headers;
import org.example.Server.Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Date;
import org.mindrot.jbcrypt.BCrypt;



public class Main {

    public static void main(String[] args) throws IOException {
        String secret ="You don't get to see my api key i removed it and replaced it";
        String hashedSecret = BCrypt.hashpw(secret, BCrypt.gensalt(12));
        Server server = Server.init(80);
        server.createContext("/",exchange -> {
            System.out.println("Accepted connection from " + exchange.getRequestURI() + " at "+ new Date() + " from IP: " + exchange.getRemoteAddress());
            String response = "Server is up!";
            exchange.sendResponseHeaders(200,response.getBytes().length);
            exchange.getResponseBody().write(response.getBytes());
            exchange.getResponseBody().close();
        });
        server.createContext("/send-sms", (exchange -> {
            System.out.println("Accepted connection from " + exchange.getRequestURI() + " at "+ new Date() + " from IP: " + exchange.getRemoteAddress());
            Headers header = exchange.getRequestHeaders();
            String key = header.getFirst("X-API-KEY");
            String number = header.getFirst("number");
            String otp = header.getFirst("otp");

            if(!BCrypt.checkpw(key, hashedSecret)){
                exchange.sendResponseHeaders(403,0);
                exchange.close();
            }
            else{
                int exit_code = send_sms(number,otp);
                if (exit_code != 0) {
                   exchange.sendResponseHeaders(500,0);

                }
                else{
                    exchange.sendResponseHeaders(200,0);
                }
                exchange.close();
            }
        }));
        server.setExecutor(null);
        server.start();
    }
    public static int send_sms(String number, String otp) {
        try {
            String message = "Dear Customer Your Twilight OTP is "+ otp +". Do not share with others. Thanking you Twilight Team.";
            ProcessBuilder pb = new ProcessBuilder(
                    "termux-sms-send",
                    "-n", number, message
            );

            Process process = pb.start();
            BufferedReader outputReader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            BufferedReader errorReader = new BufferedReader(
                    new InputStreamReader(process.getErrorStream())
            );

            String line;

            while ((line = outputReader.readLine()) != null) {
                System.out.println("OUTPUT: " + line);
            }

            // Read errors
            while ((line = errorReader.readLine()) != null) {
                System.out.println("ERROR: " + line);
            }

            return process.waitFor();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return 1;
        }
    }
}