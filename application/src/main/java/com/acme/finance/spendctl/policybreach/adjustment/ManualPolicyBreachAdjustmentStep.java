package com.acme.finance.spendctl.policybreach.adjustment;

/** One step of the manual policy breach adjustment calculation. */
public interface ManualPolicyBreachAdjustmentStep {
    String describe();

    double adjust(ManualPolicyBreachAdjustment item, double value);
}
