package com.acme.finance.cashmgmt.bankstatement.batch;

/** One step of the fallback bank statement draft calculation. */
public interface FallbackBankStatementDraftStep {
    String describe();

    double adjust(FallbackBankStatementDraft item, double value);
}
