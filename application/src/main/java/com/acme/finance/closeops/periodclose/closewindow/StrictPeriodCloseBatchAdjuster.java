package com.acme.finance.closeops.periodclose.closewindow;

/** One step of the strict period close batch calculation. */
public interface StrictPeriodCloseBatchAdjuster {
    String describe();

    double adjust(StrictPeriodCloseBatch item, double value);
}
