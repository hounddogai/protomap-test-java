package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAssignmentRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        CollateralAssignmentRateRangeRule rule = new CollateralAssignmentRateRangeRule(6.8, 2260.7);
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("x", "y");
        item.setRate(2262.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
