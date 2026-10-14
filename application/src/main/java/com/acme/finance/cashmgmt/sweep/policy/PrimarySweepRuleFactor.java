package com.acme.finance.cashmgmt.sweep.policy;

/** One step of the primary sweep rule calculation. */
public interface PrimarySweepRuleFactor {
    String describe();

    double adjust(PrimarySweepRule item, double value);
}
