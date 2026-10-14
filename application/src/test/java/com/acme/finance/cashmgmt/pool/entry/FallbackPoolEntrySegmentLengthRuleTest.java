package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolEntrySegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        FallbackPoolEntrySegmentLengthRule rule = new FallbackPoolEntrySegmentLengthRule(255);
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
