package com.acme.finance.spendctl.policybreach.metric;

/** One step of the rolling policy breach metric calculation. */
public interface RollingPolicyBreachMetricFactor {
    String describe();

    double adjust(RollingPolicyBreachMetric item, double value);
}
