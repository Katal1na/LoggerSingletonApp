package loger;

public class Main {
    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Application started");
        logger1.log("Loading data");

        logger2.log("User clicked button");
        logger2.log("Application finished");

        System.out.println("Same instance? " + (logger1 == logger2));

        logger1.showLogs();
    }
}