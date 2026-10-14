package com.acme.finance.cashmgmt.bankstatement.manifest;

/** One step of the bank statement group calculation. */
public interface BankStatementGroupFactor {
    String describe();

    double adjust(BankStatementGroup item, double value);
}
