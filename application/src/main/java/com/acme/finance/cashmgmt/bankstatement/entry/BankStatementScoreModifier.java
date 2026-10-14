package com.acme.finance.cashmgmt.bankstatement.entry;

/** One step of the bank statement score calculation. */
public interface BankStatementScoreModifier {
    String describe();

    double adjust(BankStatementScore item, double value);
}
