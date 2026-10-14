package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        JournalManifestNameLengthRule rule = new JournalManifestNameLengthRule(1000);
        JournalManifest item = JournalManifests.newJournalManifest("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
