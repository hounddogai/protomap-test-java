package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachSummaryCodeLengthRule rule = new PolicyBreachSummaryCodeLengthRule(16);
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
