package com.acme.finance.closeops.periodclose.rollup;

/** One step of the period close rollup calculation. */
public interface PeriodCloseRollupFactor {
    String describe();

    double adjust(PeriodCloseRollup item, double value);
}
