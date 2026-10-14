package com.acme.finance.spendctl.policybreach.manualbreachwindow;

/** One step of the legacy policy breach window calculation. */
public interface LegacyPolicyBreachWindowAdjuster {
    String describe();

    double adjust(LegacyPolicyBreachWindow item, double value);
}
