package service;

//import javax.mail.*;
//import javax.mail.internet.InternetAddress;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;
//import javax.mail.MessagingException;
//import javax.mail.PasswordAuthentication;
//import javax.mail.Transport;
//import javax.mail.Session;


public class SendOTPService {
    public static void sendOTP(String email, String genOTP){
        String to= email;
        String from="singhtanvi2907@gmail.com";
        String host="smtp.gmail.com";
        Properties properties =System.getProperties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

//        Session session = Session.getInstance(properties, getPasswordAuthentication() -> {
//            return new PasswordAuthentication(from,"cyqvzwukjrqbkrbb" );
//
//        });
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, "cyqvzwukjrqbkrbb"); // Use App Password, NOT Gmail password
            }
        });
        session.setDebug(true);
        try{
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject("File Enc  OTP ");
            message.setText("Your one time password for file enc app is " +genOTP);
            System.out.println("sending ....");
            Transport.send(message);
            System.out.println("Sent message successfully....");

        }
        catch (MessagingException mex){
            mex.printStackTrace();
        }

    }
}
