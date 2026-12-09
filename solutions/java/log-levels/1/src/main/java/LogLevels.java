public class LogLevels {
    
    public static String message(String logLine) {
        String[] arr = logLine.split(":");
        String message = arr[1];
        return message.trim();
    }

    public static String logLevel(String logLine) {
        String[] arr = logLine.split("[\\[\\]]");
        String error = arr[1];
        return error.toLowerCase();
    }

    public static String reformat(String logLine) {
        String message = new LogLevels().message(logLine);
        String error = new LogLevels().logLevel(logLine);
        String newLog = message + " (" + error + ")";

        return newLog;
    }
}

