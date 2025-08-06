package com.hdfc.bank.models;

public class PersonalLoan extends Loan{
    private String loanPurpose;

    public PersonalLoan(){}

    public PersonalLoan(int loanId, String customerName, double loanAmount, String loanPurpose){
        super(loanId, customerName, loanAmount);
        this.loanPurpose = loanPurpose;
    }

    public String getLoanPurpose() {
        return loanPurpose;
    }

    public void setLoanPurpose(String loanPurpose) {
        this.loanPurpose = loanPurpose;
    }

    @Override
    public double calculateEMI() {
        double interest = getLoanAmount() * 0.12 * 2;
        double totalAmount = getLoanAmount() + interest;
        return totalAmount/24;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Loan Purpose - "+loanPurpose);
    }
}
