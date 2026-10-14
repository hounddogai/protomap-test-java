package com.acme.finance.cashmgmt.bankstatement.digest;

/** One step of the bank statement target calculation. */
public interface BankStatementTargetAdjuster {
    String describe();

    double adjust(BankStatementTarget item, double value);
}
