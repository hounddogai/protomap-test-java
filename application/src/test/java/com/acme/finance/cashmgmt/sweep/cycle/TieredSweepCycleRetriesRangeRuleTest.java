package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSweepCycleRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        TieredSweepCycleRetriesRangeRule rule = new TieredSweepCycleRetriesRangeRule(3600, 86400);
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
