import java.util.*;

public classNotifier {
    private String id;
    private String name;
    private List<String> channels; // email, slack, etc.
    private Map<String, String> notifyConfigs; // key: channel, value: config e.g. email address
    private List<Notification> notifications;

    public static class Notification {
        private String id;
        private String title;
        private String message;
        private String channelId;
        private Date timestamp;

        public Notification(String id, String title, String message, String channelId) {
            this.id = id;
            this.title = title;
            this.message = message;
            this.channelId = channelId;
            this.timestamp = new Date();
        }
    }

    public Notifier(String id, String name) {
        this.id = id;
        this.name = name;
        this.channels = new ArrayList<>();
        this.notifyConfigs = new HashMap<>();
        this.notifications = new ArrayList<>();
    }

    public void addChannel(String channel) {
        this.channels.add(channel);
    }

    public void addNotifyConfig(String channel, String config) {
        this.notifyConfigs.put(channel, config);
    }

    public void sendNotification(String title, String message, String channelId) {
        Notification notification = new Notification(UUID.randomUUID().toString(), title, message, channelId);
        this.notifications.add(notification);
        // send notification logic here
    }

    public List<Notification> getNotifications() {
        return this.notifications;
    }
}