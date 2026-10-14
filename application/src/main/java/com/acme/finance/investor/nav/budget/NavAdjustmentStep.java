package com.acme.finance.investor.nav.budget;

/** One step of the nav adjustment calculation. */
public interface NavAdjustmentStep {
    String describe();

    double adjust(NavAdjustment item, double value);
}
