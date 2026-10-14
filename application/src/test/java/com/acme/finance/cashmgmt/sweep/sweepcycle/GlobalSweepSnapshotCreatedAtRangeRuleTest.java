package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        GlobalSweepSnapshotCreatedAtRangeRule rule = new GlobalSweepSnapshotCreatedAtRangeRule(255, 86400);
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
