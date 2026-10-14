package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachSegmentCodeLengthRule rule = new PolicyBreachSegmentCodeLengthRule(1000);
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
