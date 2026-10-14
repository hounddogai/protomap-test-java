package com.acme.finance.cashmgmt.bankstatement.draft;

/** One step of the bank statement agreement calculation. */
public interface BankStatementAgreementAdjuster {
    String describe();

    double adjust(BankStatementAgreement item, double value);
}
