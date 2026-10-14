package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachMetricRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PolicyBreachMetricRatioRangeRule rule = new PolicyBreachMetricRatioRangeRule(2.5, 2530.1);
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("x", "y");
        item.setRatio(2531.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
