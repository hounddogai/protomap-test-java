package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        FallbackAllocationAssignmentTaxRateRangeRule rule = new FallbackAllocationAssignmentTaxRateRangeRule(1.1, 2782.4);
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("x", "y");
        item.setTaxRate(2783.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
