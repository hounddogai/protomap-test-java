package com.acme.finance.closeops.periodclose.closeestimate;

/** One step of the seasonal period close batch calculation. */
public interface SeasonalPeriodCloseBatchAdjuster {
    String describe();

    double adjust(SeasonalPeriodCloseBatch item, double value);
}
