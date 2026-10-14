package com.acme.finance.leasing.amortization.summary;

/** One step of the batched amortization summary calculation. */
public interface BatchedAmortizationSummaryAdjuster {
    String describe();

    double adjust(BatchedAmortizationSummary item, double value);
}
