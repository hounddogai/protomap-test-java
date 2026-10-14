package com.acme.finance.leasing.amortization.amortizationsummary;

/** One step of the capped amortization summary calculation. */
public interface CappedAmortizationSummaryFactor {
    String describe();

    double adjust(CappedAmortizationSummary item, double value);
}
