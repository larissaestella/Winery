package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockServiceImplementation")

public class WineStockServiceImplementation implements WineStockService{

    @Override
    public String getMenu() {
        return "Menu de Vinhos:\n" +
                "- Cabernet Sauvignon\n" +
                "- Merlot\n" +
                "- Malbec\n" +
                "- Pinot Noir\n" +
                "- Chardonnay\n" +
                "- Sauvignon Blanc";
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado! Produto: " + name + ", Quantidade: " + quantity;
    }
}
