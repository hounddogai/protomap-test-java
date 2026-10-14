package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachMetricCodeLengthRule rule = new PolicyBreachMetricCodeLengthRule(80);
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
