/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



/**
 *
 * @author aodmk
 */
public class EWalletPayment implements Payment {
    private String provider;
    private String walletId;
    private String phoneNumber;
    private double balance;
 
    public EWalletPayment() {}
 
    public EWalletPayment(String walletId, String phoneNumber, double balance) {
        this.walletId = walletId;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }
 
    
    @Override
    public void processPayment(double amount)throws PaymentException {
       if (walletId == null || walletId.trim().isEmpty()) {
        throw new PaymentException("Wallet ID tidak boleh kosong");
    }

    if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
        throw new PaymentException("Nomor HP tidak boleh kosong");
    }

    if (amount <= 0) {
        throw new PaymentException("Jumlah tidak valid");
    }

    if (balance < amount) {
        throw new PaymentException("Saldo tidak cukup");
    }

    // kalau valid → kurangi saldo
    this.balance -= amount;
    }
    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }
    
    public String getWalletId() { return walletId; }
    public void setWalletId(String walletId) { this.walletId = walletId; }
 
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
 
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
