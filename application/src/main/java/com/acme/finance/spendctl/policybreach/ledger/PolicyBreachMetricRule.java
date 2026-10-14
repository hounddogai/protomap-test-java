package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;

/** A rule a policy breach metric must pass. Check returns its problems, or none. */
public interface PolicyBreachMetricRule {
    List<String> check(PolicyBreachMetric item);
}
