package com.acme.finance.closeops.accrual.adjustment;

/** One step of the accrual summary calculation. */
public interface AccrualSummaryAdjuster {
    String describe();

    double adjust(AccrualSummary item, double value);
}
