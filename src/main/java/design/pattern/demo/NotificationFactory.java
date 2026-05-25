package design.pattern.demo;

import java.util.ArrayList;
import java.util.List;

public class NotificationFactory {

    public Notification sendNotification(String type) {

        if(type.equals("Email")) {
            return new EmailNotification();

        } else if(type.equals("SMS")) {
            return new SmsNotification();
        }

        throw new IllegalArgumentException("invalid type");
    }

    public List<Notification> sendNotification(List<String> types) {

        List<Notification> notifications = new ArrayList<>();

        for(String type : types) {

            if(type.equals("Email")) {
                notifications.add(new EmailNotification());

            } else if(type.equals("SMS")) {
                notifications.add(new SmsNotification());

            } else {
                throw new IllegalArgumentException("invalid type");
            }
        }

        return notifications;
    }
}