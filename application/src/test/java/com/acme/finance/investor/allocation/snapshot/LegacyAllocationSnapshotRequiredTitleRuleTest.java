package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyAllocationSnapshotRequiredTitleRule rule = new LegacyAllocationSnapshotRequiredTitleRule("legacy allocation snapshot needs a value");
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
