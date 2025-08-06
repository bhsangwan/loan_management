package com.hdfc.bank.models;

public class HomeLoan extends Loan{
    private String propertyAddress;

    public HomeLoan(){}

    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress){
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    public String getPropertyAddress() {
        return propertyAddress;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double interest = getLoanAmount() * 0.9 * 2;
        double totalAmount = getLoanAmount() + interest;
        return totalAmount/24;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Home Address - "+propertyAddress);
    }
}
