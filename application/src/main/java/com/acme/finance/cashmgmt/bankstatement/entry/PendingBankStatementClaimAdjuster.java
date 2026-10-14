package com.acme.finance.cashmgmt.bankstatement.entry;

/** One step of the pending bank statement claim calculation. */
public interface PendingBankStatementClaimAdjuster {
    String describe();

    double adjust(PendingBankStatementClaim item, double value);
}
