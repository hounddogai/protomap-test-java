package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** One step of the bank statement window calculation. */
public interface BankStatementWindowStep {
    String describe();

    double adjust(BankStatementWindow item, double value);
}
