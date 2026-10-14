package com.acme.finance.closeops.accrual.preference;

/** One step of the adaptive accrual entry calculation. */
public interface AdaptiveAccrualEntryModifier {
    String describe();

    double adjust(AdaptiveAccrualEntry item, double value);
}
