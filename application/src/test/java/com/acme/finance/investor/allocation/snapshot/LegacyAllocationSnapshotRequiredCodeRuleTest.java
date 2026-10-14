package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyAllocationSnapshotRequiredCodeRule rule = new LegacyAllocationSnapshotRequiredCodeRule("legacy allocation snapshot needs a value");
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
