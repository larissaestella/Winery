package br.com.fiap.winery;

import jakarta.xml.ws.Endpoint;

public class Loader {
    public static void main(String[] args) {
        WineStockServiceImplementation wineStock = new WineStockServiceImplementation();
        WineWarningServiceImplementation wineWarning = new WineWarningServiceImplementation();

        Endpoint.publish("http://localhost:8085/WineStockService", new WineStockServiceImplementation());
        System.out.println("Serviço publicado com sucesso!");

        Endpoint.publish("http://localhost:8086/WineWarningService", new WineWarningServiceImplementation());
        System.out.println("Serviço 2 publicado com sucesso!");

    }
}
