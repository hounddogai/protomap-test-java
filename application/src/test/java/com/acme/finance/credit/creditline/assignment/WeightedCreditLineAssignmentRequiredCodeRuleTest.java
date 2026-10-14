package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedCreditLineAssignmentRequiredCodeRule rule = new WeightedCreditLineAssignmentRequiredCodeRule("weighted credit line assignment needs an entry");
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
