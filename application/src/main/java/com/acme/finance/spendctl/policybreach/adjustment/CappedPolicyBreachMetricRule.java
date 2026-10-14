package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;

/** A rule a capped policy breach metric must pass. Check returns its problems, or none. */
public interface CappedPolicyBreachMetricRule {
    List<String> check(CappedPolicyBreachMetric item);
}
