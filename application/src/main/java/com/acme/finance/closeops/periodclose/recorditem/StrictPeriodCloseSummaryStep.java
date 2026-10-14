package com.acme.finance.closeops.periodclose.recorditem;

/** One step of the strict period close summary calculation. */
public interface StrictPeriodCloseSummaryStep {
    String describe();

    double adjust(StrictPeriodCloseSummary item, double value);
}
