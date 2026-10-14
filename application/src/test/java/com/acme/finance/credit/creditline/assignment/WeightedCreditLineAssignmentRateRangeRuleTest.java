package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineAssignmentRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        WeightedCreditLineAssignmentRateRangeRule rule = new WeightedCreditLineAssignmentRateRangeRule(6.6, 2140.8);
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("x", "y");
        item.setRate(2142.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
