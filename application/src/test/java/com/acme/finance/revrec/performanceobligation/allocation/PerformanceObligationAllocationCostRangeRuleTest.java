package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAllocationCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        PerformanceObligationAllocationCostRangeRule rule = new PerformanceObligationAllocationCostRangeRule(2.1, 3745.7);
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("x", "y");
        item.setCost(3747.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
