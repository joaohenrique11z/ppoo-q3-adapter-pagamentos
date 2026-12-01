import java.util.Objects;

public class MPayToPPayAdapter implements PPay {

    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        this.mpay = Objects.requireNonNull(mpay, "Objeto MPay nao pode ser nulo");
    }

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    @Override
    public String getCardExpMonthDate() {
        return mpay.getCardExpMonth() + "/" + mpay.getCardExpYear();
    }

    @Override
    public Integer getCVVNo() {
        Short cvv = mpay.getCardCVVNo();
        return cvv != null ? cvv.intValue() : null;
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        if (cardExpMonthDate != null && cardExpMonthDate.contains("/")) {
            String[] partes = cardExpMonthDate.split("/", 2);
            mpay.setCardExpMonth(partes[0]);
            mpay.setCardExpYear(partes[1]);
        }
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        mpay.setCardCVVNo(cVVNo != null ? cVVNo.shortValue() : null);
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}
