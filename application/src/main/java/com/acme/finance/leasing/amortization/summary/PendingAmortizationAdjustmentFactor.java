package com.acme.finance.leasing.amortization.summary;

/** One step of the pending amortization adjustment calculation. */
public interface PendingAmortizationAdjustmentFactor {
    String describe();

    double adjust(PendingAmortizationAdjustment item, double value);
}
