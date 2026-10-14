package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAllocationWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PerformanceObligationAllocationWindowDaysRangeRule rule = new PerformanceObligationAllocationWindowDaysRangeRule(80, 255);
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
