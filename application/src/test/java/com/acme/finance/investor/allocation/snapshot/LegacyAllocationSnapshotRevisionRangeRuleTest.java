package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LegacyAllocationSnapshotRevisionRangeRule rule = new LegacyAllocationSnapshotRevisionRangeRule(255, 255);
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
