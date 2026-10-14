package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingPolicyBreachMetricRequiredTitleRule rule = new RollingPolicyBreachMetricRequiredTitleRule("rolling policy breach metric needs an entry");
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
