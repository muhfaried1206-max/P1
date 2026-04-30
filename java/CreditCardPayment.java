/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aodmk
 */
public class CreditCardPayment implements Payment {
    private String cardNumber;
    private String cardHolder;
    private String expiryDate;
    private String cvv;
 
    public CreditCardPayment() {}
 
    public CreditCardPayment(String cardNumber, String cardHolder, String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }
     public void processPayment(double amount) throws PaymentException {

        if (cardNumber == null || cardNumber.trim().isEmpty()) {
            throw new PaymentException("Card number tidak boleh kosong");
        }

        if (cardHolder == null || cardHolder.trim().isEmpty()) {
            throw new PaymentException("Card holder tidak boleh kosong");
        }

        if (expiryDate == null || expiryDate.trim().isEmpty()) {
            throw new PaymentException("Expiry date tidak valid");
        }

        if (cvv == null || cvv.trim().length() < 3) {
            throw new PaymentException("CVV tidak valid");
        }

        if (amount <= 0) {
            throw new PaymentException("Jumlah pembayaran tidak valid");
        }

        // kalau semua valid → SUKSES (tidak throw apa pun)
    }
 
    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
 
    public String getCardHolder() { return cardHolder; }
    public void setCardHolder(String cardHolder) { this.cardHolder = cardHolder; }
 
    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
 
    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }
}
