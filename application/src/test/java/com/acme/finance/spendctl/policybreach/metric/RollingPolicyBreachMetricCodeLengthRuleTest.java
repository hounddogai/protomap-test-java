package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingPolicyBreachMetricCodeLengthRule rule = new RollingPolicyBreachMetricCodeLengthRule(255);
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
