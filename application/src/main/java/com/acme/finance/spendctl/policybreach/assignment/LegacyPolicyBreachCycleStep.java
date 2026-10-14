package com.acme.finance.spendctl.policybreach.assignment;

/** One step of the legacy policy breach cycle calculation. */
public interface LegacyPolicyBreachCycleStep {
    String describe();

    double adjust(LegacyPolicyBreachCycle item, double value);
}
