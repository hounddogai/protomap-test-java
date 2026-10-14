package com.acme.finance.spendctl.policybreach.breachwindow;

/** One step of the weighted policy breach assignment calculation. */
public interface WeightedPolicyBreachAssignmentStep {
    String describe();

    double adjust(WeightedPolicyBreachAssignment item, double value);
}
