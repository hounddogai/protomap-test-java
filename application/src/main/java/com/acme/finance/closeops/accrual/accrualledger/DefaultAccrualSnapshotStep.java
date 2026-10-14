package com.acme.finance.closeops.accrual.accrualledger;

/** One step of the default accrual snapshot calculation. */
public interface DefaultAccrualSnapshotStep {
    String describe();

    double adjust(DefaultAccrualSnapshot item, double value);
}
