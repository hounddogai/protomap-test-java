package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;

/** A rule a rolling policy breach metric must pass. Check returns its problems, or none. */
public interface RollingPolicyBreachMetricRule {
    List<String> check(RollingPolicyBreachMetric item);
}
