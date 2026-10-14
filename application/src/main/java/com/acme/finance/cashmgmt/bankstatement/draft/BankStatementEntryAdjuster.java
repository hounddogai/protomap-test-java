package com.acme.finance.cashmgmt.bankstatement.draft;

/** One step of the bank statement entry calculation. */
public interface BankStatementEntryAdjuster {
    String describe();

    double adjust(BankStatementEntry item, double value);
}
