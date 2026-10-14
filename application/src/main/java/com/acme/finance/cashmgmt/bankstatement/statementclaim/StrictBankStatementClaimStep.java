package com.acme.finance.cashmgmt.bankstatement.statementclaim;

/** One step of the strict bank statement claim calculation. */
public interface StrictBankStatementClaimStep {
    String describe();

    double adjust(StrictBankStatementClaim item, double value);
}
