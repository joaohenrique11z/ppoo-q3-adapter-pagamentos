public class Main {

    public static void main(String[] args) {
        // Objeto ja utilizado nas 100 classes do e-commerce (MercadoPapo - MPay)
        MPay pagamentoMercadoPapo = new MpayImpl();
        pagamentoMercadoPapo.setCustomerName("Joao Henrique");
        pagamentoMercadoPapo.setCreditCardNo("4532-1122-3344-5566");
        pagamentoMercadoPapo.setCardExpMonth("09");
        pagamentoMercadoPapo.setCardExpYear("2028");
        pagamentoMercadoPapo.setCardCVVNo((short) 345);
        pagamentoMercadoPapo.setAmount(299.90);

        // Adaptando MPay para a interface PPay exigida pelo novo fornecedor (PayPal)
        PPay pagamentoPayPal = new MPayToPPayAdapter(pagamentoMercadoPapo);

        System.out.println("=== Testando pagamento via PayPal (PPay) usando Adapter ===");
        testPPay(pagamentoPayPal);
    }

    public static void testPPay(PPay pp) {
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}
