package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPoolEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyPoolEntryLabelLengthRule rule = new LegacyPoolEntryLabelLengthRule(86400);
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
