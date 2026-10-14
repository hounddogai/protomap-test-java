package com.acme.finance.cashmgmt.bankstatement.draft;

/** One step of the bank statement draft calculation. */
public interface BankStatementDraftStep {
    String describe();

    double adjust(BankStatementDraft item, double value);
}
