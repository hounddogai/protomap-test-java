package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        GlobalSweepSnapshotCapacityRangeRule rule = new GlobalSweepSnapshotCapacityRangeRule(64, 80);
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
