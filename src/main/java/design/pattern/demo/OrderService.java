package design.pattern.demo;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OrderService {

        public void sendNotification() {

            NotificationFactory notificationFactory = new NotificationFactory();

            List<Notification> notification = notificationFactory.sendNotification(new ArrayList<>(Arrays.asList("EMAIl", "SMS")));
            for (Notification notification1 : notification) {
                notification1.send();
            }
        }
    }



