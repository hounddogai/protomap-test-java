package com.acme.finance.cashmgmt.bankstatement.variance;

/** One step of the pending bank statement rollup calculation. */
public interface PendingBankStatementRollupFactor {
    String describe();

    double adjust(PendingBankStatementRollup item, double value);
}
