package com.acme.finance.leasing.amortization.amortizationsummary;

/** One step of the amortization batch calculation. */
public interface AmortizationBatchAdjuster {
    String describe();

    double adjust(AmortizationBatch item, double value);
}
