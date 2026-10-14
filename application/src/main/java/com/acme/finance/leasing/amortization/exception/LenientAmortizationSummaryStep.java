package com.acme.finance.leasing.amortization.exception;

/** One step of the lenient amortization summary calculation. */
public interface LenientAmortizationSummaryStep {
    String describe();

    double adjust(LenientAmortizationSummary item, double value);
}
