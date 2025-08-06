package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.services.LoanService;

public class Main {
    public static void main(String[] args) {
        Loan Hloan = new HomeLoan(101, "Bhavesh", 200000.00, "Gurgaon");
        Loan Ploan = new PersonalLoan(103, "Reeta", 400000.00, "For Ghar Ka Kharcha");

        LoanService service = new LoanService();
        service.printEMIDetails(Hloan);
        service.printEMIDetails(Ploan);

    }
}