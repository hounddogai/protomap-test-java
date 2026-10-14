package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientPolicyBreachAssignmentCodeLengthRule rule = new LenientPolicyBreachAssignmentCodeLengthRule(1000);
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
