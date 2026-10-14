package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationEstimateFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AllocationEstimateFxRateRangeRule rule = new AllocationEstimateFxRateRangeRule(5.6, 1757.7);
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("x", "y");
        item.setFxRate(1759.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
