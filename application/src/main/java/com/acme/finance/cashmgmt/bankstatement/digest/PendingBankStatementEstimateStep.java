package com.acme.finance.cashmgmt.bankstatement.digest;

/** One step of the pending bank statement estimate calculation. */
public interface PendingBankStatementEstimateStep {
    String describe();

    double adjust(PendingBankStatementEstimate item, double value);
}
