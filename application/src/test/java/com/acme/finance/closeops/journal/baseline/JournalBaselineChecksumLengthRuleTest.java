package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalBaselineChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        JournalBaselineChecksumLengthRule rule = new JournalBaselineChecksumLengthRule(32);
        JournalBaseline item = JournalBaselines.newJournalBaseline("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
