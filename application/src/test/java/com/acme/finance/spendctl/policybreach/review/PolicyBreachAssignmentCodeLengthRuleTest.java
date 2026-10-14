package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachAssignmentCodeLengthRule rule = new PolicyBreachAssignmentCodeLengthRule(255);
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
