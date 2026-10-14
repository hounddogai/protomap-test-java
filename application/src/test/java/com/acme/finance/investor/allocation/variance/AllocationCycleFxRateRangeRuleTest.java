package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationCycleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AllocationCycleFxRateRangeRule rule = new AllocationCycleFxRateRangeRule(8.3, 788.9);
        AllocationCycle item = AllocationCycles.newAllocationCycle("x", "y");
        item.setFxRate(790.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
