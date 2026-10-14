package com.acme.finance.closeops.periodclose.estimate;

/** One step of the period close bundle calculation. */
public interface PeriodCloseBundleModifier {
    String describe();

    double adjust(PeriodCloseBundle item, double value);
}
