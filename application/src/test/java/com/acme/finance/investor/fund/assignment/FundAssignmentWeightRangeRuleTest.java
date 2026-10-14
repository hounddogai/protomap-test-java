package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAssignmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FundAssignmentWeightRangeRule rule = new FundAssignmentWeightRangeRule(9.2, 3382.1);
        FundAssignment item = FundAssignments.newFundAssignment("x", "y");
        item.setWeight(3383.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
