package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationSnapshotCodeLengthRule rule = new AllocationSnapshotCodeLengthRule(64);
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
