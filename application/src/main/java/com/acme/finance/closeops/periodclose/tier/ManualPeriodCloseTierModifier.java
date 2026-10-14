package com.acme.finance.closeops.periodclose.tier;

/** One step of the manual period close tier calculation. */
public interface ManualPeriodCloseTierModifier {
    String describe();

    double adjust(ManualPeriodCloseTier item, double value);
}
