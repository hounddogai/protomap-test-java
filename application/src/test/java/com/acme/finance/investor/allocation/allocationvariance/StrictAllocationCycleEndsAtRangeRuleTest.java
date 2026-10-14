package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        StrictAllocationCycleEndsAtRangeRule rule = new StrictAllocationCycleEndsAtRangeRule(1000, 1000);
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
