package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachMetricCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        CappedPolicyBreachMetricCapacityRangeRule rule = new CappedPolicyBreachMetricCapacityRangeRule(255, 86400);
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
