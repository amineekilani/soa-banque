package serveur;

import java.util.List;

import javax.xml.ws.Endpoint;

import services.BanqueService;

public class Serveur {
    public static void main(String[] args) {
        String url = "http://localhost:9090/BanqueService";
        Endpoint.publish(url, new BanqueService());
        System.out.println("Service déployé.");
    }
}