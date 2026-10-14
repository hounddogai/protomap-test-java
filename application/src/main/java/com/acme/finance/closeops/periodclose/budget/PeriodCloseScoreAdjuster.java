package com.acme.finance.closeops.periodclose.budget;

/** One step of the period close score calculation. */
public interface PeriodCloseScoreAdjuster {
    String describe();

    double adjust(PeriodCloseScore item, double value);
}
