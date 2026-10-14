package com.acme.finance.closeops.accrual.manifest;

/** One step of the accrual entry calculation. */
public interface AccrualEntryStep {
    String describe();

    double adjust(AccrualEntry item, double value);
}
