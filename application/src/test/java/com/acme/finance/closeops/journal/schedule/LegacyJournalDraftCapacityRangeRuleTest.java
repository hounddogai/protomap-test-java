package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyJournalDraftCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LegacyJournalDraftCapacityRangeRule rule = new LegacyJournalDraftCapacityRangeRule(64, 64);
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("x", "y");
        item.setCapacity(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
