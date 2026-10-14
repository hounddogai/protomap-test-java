package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedPolicyBreachAssignmentCodeLengthRule rule = new WeightedPolicyBreachAssignmentCodeLengthRule(32);
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
