package com.acme.finance.spendctl.policybreach.baseline;

/** One step of the weighted policy breach draft calculation. */
public interface WeightedPolicyBreachDraftStep {
    String describe();

    double adjust(WeightedPolicyBreachDraft item, double value);
}
