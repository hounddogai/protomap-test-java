package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachMetricTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CappedPolicyBreachMetricTenorDaysRangeRule rule = new CappedPolicyBreachMetricTenorDaysRangeRule(80, 86400);
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
