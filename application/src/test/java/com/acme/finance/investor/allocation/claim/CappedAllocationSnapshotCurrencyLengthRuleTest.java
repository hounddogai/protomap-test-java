package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CappedAllocationSnapshotCurrencyLengthRule rule = new CappedAllocationSnapshotCurrencyLengthRule(3600);
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("x", "y");
        item.setCurrency("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
