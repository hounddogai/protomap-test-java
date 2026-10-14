package com.acme.finance.spendctl.policybreach.adjustment;

/** One step of the capped policy breach metric calculation. */
public interface CappedPolicyBreachMetricAdjuster {
    String describe();

    double adjust(CappedPolicyBreachMetric item, double value);
}
