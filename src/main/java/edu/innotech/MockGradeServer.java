package edu.innotech;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicBoolean;

public class MockGradeServer {
    private static HttpServer server;
    private static final AtomicBoolean running = new AtomicBoolean(false);

    public static void start() throws IOException {
        if (running.get()) return;
        server = HttpServer.create(new InetSocketAddress("localhost", 5352), 0);
        server.createContext("/checkGrade", new CheckGradeHandler());
        server.setExecutor(null);
        server.start();
        running.set(true);
        System.out.println("Mock server started on http://localhost:5352");
    }

    public static void stop() {
        if (server != null) {
            server.stop(0);
            running.set(false);
            System.out.println("Mock server stopped");
        }
    }

    static class CheckGradeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {
                exchange.sendResponseHeaders(405, -1);
                return;
            }
            String query = exchange.getRequestURI().getQuery();
            int grade = -1;
            boolean valid = false;
            if (query != null && query.startsWith("grade=")) {
                try {
                    grade = Integer.parseInt(query.substring(6));
                    valid = grade >= 1 && grade <= 5;
                } catch (NumberFormatException ignored) {

                }
            }
            String response = String.valueOf(valid);
            exchange.sendResponseHeaders(200, response.getBytes().length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }
}
