package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationEntrySourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        GlobalAllocationEntrySourceLengthRule rule = new GlobalAllocationEntrySourceLengthRule(16);
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("x", "y");
        item.setSource("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
