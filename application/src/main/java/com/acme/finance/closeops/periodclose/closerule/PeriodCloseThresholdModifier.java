package com.acme.finance.closeops.periodclose.closerule;

/** One step of the period close threshold calculation. */
public interface PeriodCloseThresholdModifier {
    String describe();

    double adjust(PeriodCloseThreshold item, double value);
}
