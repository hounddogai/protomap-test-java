package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAssignmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CollateralAssignmentDiscountRangeRule rule = new CollateralAssignmentDiscountRangeRule(2.2, 2891.1);
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("x", "y");
        item.setDiscount(2892.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
