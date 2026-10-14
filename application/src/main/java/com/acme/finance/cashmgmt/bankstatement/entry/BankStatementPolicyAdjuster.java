package com.acme.finance.cashmgmt.bankstatement.entry;

/** One step of the bank statement policy calculation. */
public interface BankStatementPolicyAdjuster {
    String describe();

    double adjust(BankStatementPolicy item, double value);
}
