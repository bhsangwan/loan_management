package com.hdfc.bank.models;

public abstract class Loan {
    public final String BANK_NAME = "HDFC Bank";
    private int loanId;
    private String customerName;
    private double loanAmount;

    public Loan(){}

    public Loan(int loanId, String customerName, double loanAmount) {
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
    }

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();

    public void printDetails(){
        System.out.println(BANK_NAME+"|"+loanId+"|"+customerName+"|"+loanAmount);
    }

    @Override
    public String toString(){
        return loanId+"|"+customerName+"|"+loanAmount;
    }
}
