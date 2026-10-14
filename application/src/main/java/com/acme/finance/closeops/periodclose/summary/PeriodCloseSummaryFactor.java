package com.acme.finance.closeops.periodclose.summary;

/** One step of the period close summary calculation. */
public interface PeriodCloseSummaryFactor {
    String describe();

    double adjust(PeriodCloseSummary item, double value);
}
