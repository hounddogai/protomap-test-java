package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAllocationLedgerRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ManualAllocationLedgerRegionLengthRule rule = new ManualAllocationLedgerRegionLengthRule(32);
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
