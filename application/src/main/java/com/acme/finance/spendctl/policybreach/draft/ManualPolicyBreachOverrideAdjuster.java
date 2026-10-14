package com.acme.finance.spendctl.policybreach.draft;

/** One step of the manual policy breach override calculation. */
public interface ManualPolicyBreachOverrideAdjuster {
    String describe();

    double adjust(ManualPolicyBreachOverride item, double value);
}
