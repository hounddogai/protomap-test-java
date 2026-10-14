package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        StrictAllocationCycleRequiredRegionRule rule = new StrictAllocationCycleRequiredRegionRule("strict allocation cycle needs a value");
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
