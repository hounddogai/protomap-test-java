package com.acme.finance.spendctl.policybreach.breachmetric;

/** One step of the weighted policy breach metric calculation. */
public interface WeightedPolicyBreachMetricModifier {
    String describe();

    double adjust(WeightedPolicyBreachMetric item, double value);
}
