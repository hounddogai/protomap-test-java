package com.acme.finance.cashmgmt.bankstatement.statementdraft;

/** One step of the rolling bank statement draft calculation. */
public interface RollingBankStatementDraftModifier {
    String describe();

    double adjust(RollingBankStatementDraft item, double value);
}
