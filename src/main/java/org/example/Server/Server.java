package org.example.Server;

import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.*;
import java.util.Collections;
import java.util.concurrent.Executor;

public class Server {
    private int port;
    private HttpServer server;
    public static Server init(int port ) throws IOException {
        Server server = new Server();
        server.port = port;
        server.server=HttpServer.create(new InetSocketAddress(port), 50);
        System.out.println("Server initialized.....");
        return server;
    }

    public void createContext(String path, HttpHandler handler) {
        server.createContext(path, handler);
    }

    public void setExecutor(Executor executor) {
        server.setExecutor(executor);
    }

    public void start() throws UnknownHostException, SocketException {
        server.start();
        for (NetworkInterface ni : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            for (InetAddress address : Collections.list(ni.getInetAddresses())) {
                if (!address.isLoopbackAddress() && address.getAddress().length == 4) {
                    System.out.println("Server running on: " + ni.getName() + " → " + "http://" + address.getHostAddress() + ":" + port);
                }
            }
        }
    }
}
