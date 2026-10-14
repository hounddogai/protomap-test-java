package com.acme.finance.spendctl.policybreach.plan;

/** One step of the batched policy breach override calculation. */
public interface BatchedPolicyBreachOverrideFactor {
    String describe();

    double adjust(BatchedPolicyBreachOverride item, double value);
}
