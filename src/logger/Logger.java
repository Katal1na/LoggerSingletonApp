package loger;

import java.util.ArrayList;
import java.util.List;

public class Logger {

    private static Logger instance;

    private List<String> logs;

    private Logger() {
        logs = new ArrayList<>();
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        logs.add(message);
        System.out.println("LOG: " + message);
    }

    public void showLogs() {
        System.out.println("\n--- ALL LOGS ---");
        for (String log : logs) {
            System.out.println(log);
        }
    }
}