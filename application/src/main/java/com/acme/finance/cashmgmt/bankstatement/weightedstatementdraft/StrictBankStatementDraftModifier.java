package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** One step of the strict bank statement draft calculation. */
public interface StrictBankStatementDraftModifier {
    String describe();

    double adjust(StrictBankStatementDraft item, double value);
}
