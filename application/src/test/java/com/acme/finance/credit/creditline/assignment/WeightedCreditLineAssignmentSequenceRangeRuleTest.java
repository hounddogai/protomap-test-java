package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineAssignmentSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        WeightedCreditLineAssignmentSequenceRangeRule rule = new WeightedCreditLineAssignmentSequenceRangeRule(64, 86400);
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
