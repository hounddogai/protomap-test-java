package com.acme.finance.spendctl.policybreach.assignment;

/** One step of the weighted policy breach summary calculation. */
public interface WeightedPolicyBreachSummaryModifier {
    String describe();

    double adjust(WeightedPolicyBreachSummary item, double value);
}
