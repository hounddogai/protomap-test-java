package com.acme.finance.closeops.periodclose.variance;

/** One step of the period close batch calculation. */
public interface PeriodCloseBatchAdjuster {
    String describe();

    double adjust(PeriodCloseBatch item, double value);
}
