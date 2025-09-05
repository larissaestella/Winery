package br.com.fiap.winery;

import br.com.fiap.winery.clients.WineStockServiceImplementation;
import br.com.fiap.winery.client.WineWarningServiceImplementation;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;

public class ApplicationClient2 {
    public static void main(String[] args) throws Exception {
        URL url = new URL("http://localhost:8085/WineStockService?wsdl");
        QName qName = new QName("http://winery.fiap.com.br/", "WineStockServiceImplementationService");
        Service service = Service.create(url, qName);

        WineStockServiceImplementation wineStockService = service.getPort(WineStockServiceImplementation.class);
        String order = wineStockService.placeOrder("Cabernet Sauvignon", 3);
        System.out.println(order);

        URL url2 = new URL("http://localhost:8086/WineWarningService?wsdl");
        QName qName2 = new QName("http://winery.fiap.com.br/", "WineWarningServiceImplementationService");

        Service service2 = Service.create(url2, qName2);
        WineWarningServiceImplementation wineWarningService = service2.getPort(WineWarningServiceImplementation.class);
        String warn = wineWarningService.sendWarn();
        System.out.println(warn);
    }
}
