package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        GlobalSweepSnapshotSegmentLengthRule rule = new GlobalSweepSnapshotSegmentLengthRule(3600);
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
