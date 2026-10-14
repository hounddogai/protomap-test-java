package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackPoolEntryLabelLengthRule rule = new FallbackPoolEntryLabelLengthRule(32);
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
