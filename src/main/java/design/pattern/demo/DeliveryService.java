package design.pattern.demo;

public class DeliveryService {

    public void sendNotification(){
        NotificationFactory notificationFactory = new NotificationFactory();

      Notification notification =  notificationFactory.sendNotification("SMS");
      notification.send();

    }

}
