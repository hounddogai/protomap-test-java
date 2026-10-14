package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAssignmentUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        PolicyBreachAssignmentUnitLengthRule rule = new PolicyBreachAssignmentUnitLengthRule(255);
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("x", "y");
        item.setUnit("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
