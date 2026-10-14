package com.acme.finance.leasing.amortization.amortizationoverride;

/** One step of the amortization summary calculation. */
public interface AmortizationSummaryStep {
    String describe();

    double adjust(AmortizationSummary item, double value);
}
