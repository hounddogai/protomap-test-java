package com.acme.finance.closeops.periodclose.recorditem;

/** One step of the seasonal period close record calculation. */
public interface SeasonalPeriodCloseRecordAdjuster {
    String describe();

    double adjust(SeasonalPeriodCloseRecord item, double value);
}
