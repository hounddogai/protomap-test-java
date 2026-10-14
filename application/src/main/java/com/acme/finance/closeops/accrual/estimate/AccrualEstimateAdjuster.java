package com.acme.finance.closeops.accrual.estimate;

/** One step of the accrual estimate calculation. */
public interface AccrualEstimateAdjuster {
    String describe();

    double adjust(AccrualEstimate item, double value);
}
