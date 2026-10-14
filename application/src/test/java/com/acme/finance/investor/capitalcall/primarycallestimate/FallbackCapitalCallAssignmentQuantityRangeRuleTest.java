package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FallbackCapitalCallAssignmentQuantityRangeRule rule = new FallbackCapitalCallAssignmentQuantityRangeRule(1000, 3600);
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
