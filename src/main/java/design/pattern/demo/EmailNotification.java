package design.pattern.demo;

public class EmailNotification  implements Notification{
    public void send(){
        System.out.println("Sending email");
    }
}
