package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        RollingPolicyBreachMetricRequiredGlAccountRule rule = new RollingPolicyBreachMetricRequiredGlAccountRule("rolling policy breach metric needs a value");
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
