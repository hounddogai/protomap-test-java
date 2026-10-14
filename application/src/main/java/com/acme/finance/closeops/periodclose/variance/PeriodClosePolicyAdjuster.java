package com.acme.finance.closeops.periodclose.variance;

/** One step of the period close policy calculation. */
public interface PeriodClosePolicyAdjuster {
    String describe();

    double adjust(PeriodClosePolicy item, double value);
}
