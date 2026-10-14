package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingEntryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingFilingEntryNameLengthRule rule = new RollingFilingEntryNameLengthRule(32);
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
