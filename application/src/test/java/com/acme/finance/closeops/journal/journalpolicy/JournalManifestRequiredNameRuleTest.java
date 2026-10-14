package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        JournalManifestRequiredNameRule rule = new JournalManifestRequiredNameRule("journal manifest needs an entry");
        JournalManifest item = JournalManifests.newJournalManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
