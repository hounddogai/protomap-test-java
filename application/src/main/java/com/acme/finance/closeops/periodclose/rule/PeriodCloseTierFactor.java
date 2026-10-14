package com.acme.finance.closeops.periodclose.rule;

/** One step of the period close tier calculation. */
public interface PeriodCloseTierFactor {
    String describe();

    double adjust(PeriodCloseTier item, double value);
}
