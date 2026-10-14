package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyAllocationSnapshotTitleLengthRule rule = new LegacyAllocationSnapshotTitleLengthRule(32);
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
