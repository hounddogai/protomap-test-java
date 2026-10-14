package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedAllocationSnapshotRequiredCodeRule rule = new CappedAllocationSnapshotRequiredCodeRule("capped allocation snapshot needs a value");
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
