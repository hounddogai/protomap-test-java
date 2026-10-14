package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.List;

/** A rule a weighted policy breach metric must pass. Check returns its problems, or none. */
public interface WeightedPolicyBreachMetricRule {
    List<String> check(WeightedPolicyBreachMetric item);
}
