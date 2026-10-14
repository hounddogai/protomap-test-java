package com.acme.finance.spendctl.policybreach.manualbreachwindow;

/** One step of the tiered policy breach score calculation. */
public interface TieredPolicyBreachScoreAdjuster {
    String describe();

    double adjust(TieredPolicyBreachScore item, double value);
}
