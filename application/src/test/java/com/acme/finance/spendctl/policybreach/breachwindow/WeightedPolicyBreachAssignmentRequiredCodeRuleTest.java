package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedPolicyBreachAssignmentRequiredCodeRule rule = new WeightedPolicyBreachAssignmentRequiredCodeRule("weighted policy breach assignment needs an entry");
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
