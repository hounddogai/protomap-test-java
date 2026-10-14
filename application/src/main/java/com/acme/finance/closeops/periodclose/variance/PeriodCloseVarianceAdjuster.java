package com.acme.finance.closeops.periodclose.variance;

/** One step of the period close variance calculation. */
public interface PeriodCloseVarianceAdjuster {
    String describe();

    double adjust(PeriodCloseVariance item, double value);
}
