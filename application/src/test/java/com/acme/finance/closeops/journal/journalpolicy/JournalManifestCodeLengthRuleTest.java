package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalManifestCodeLengthRule rule = new JournalManifestCodeLengthRule(64);
        JournalManifest item = JournalManifests.newJournalManifest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
