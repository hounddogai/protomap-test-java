package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        FallbackCapitalCallAssignmentFloorValueRangeRule rule = new FallbackCapitalCallAssignmentFloorValueRangeRule(8.4, 2672.4);
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("x", "y");
        item.setFloorValue(2673.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
