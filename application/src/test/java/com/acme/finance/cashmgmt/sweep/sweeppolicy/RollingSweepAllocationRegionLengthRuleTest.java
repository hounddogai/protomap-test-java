package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSweepAllocationRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RollingSweepAllocationRegionLengthRule rule = new RollingSweepAllocationRegionLengthRule(1000);
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("x", "y");
        item.setRegion("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
