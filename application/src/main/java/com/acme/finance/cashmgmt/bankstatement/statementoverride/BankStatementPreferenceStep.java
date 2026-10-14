package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** One step of the bank statement preference calculation. */
public interface BankStatementPreferenceStep {
    String describe();

    double adjust(BankStatementPreference item, double value);
}
