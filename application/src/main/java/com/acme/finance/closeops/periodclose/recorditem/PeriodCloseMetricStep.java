package com.acme.finance.closeops.periodclose.recorditem;

/** One step of the period close metric calculation. */
public interface PeriodCloseMetricStep {
    String describe();

    double adjust(PeriodCloseMetric item, double value);
}
