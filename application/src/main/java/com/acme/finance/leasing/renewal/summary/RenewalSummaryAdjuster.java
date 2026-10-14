package com.acme.finance.leasing.renewal.summary;

/** One step of the renewal summary calculation. */
public interface RenewalSummaryAdjuster {
    String describe();

    double adjust(RenewalSummary item, double value);
}
