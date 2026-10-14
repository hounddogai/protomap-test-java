package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationSnapshotRequiredCodeRule rule = new AllocationSnapshotRequiredCodeRule("allocation snapshot needs a value");
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
