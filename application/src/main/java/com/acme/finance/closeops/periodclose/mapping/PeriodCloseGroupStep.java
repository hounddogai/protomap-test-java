package com.acme.finance.closeops.periodclose.mapping;

/** One step of the period close group calculation. */
public interface PeriodCloseGroupStep {
    String describe();

    double adjust(PeriodCloseGroup item, double value);
}
