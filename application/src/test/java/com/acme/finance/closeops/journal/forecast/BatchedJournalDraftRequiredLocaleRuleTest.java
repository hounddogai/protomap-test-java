package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedJournalDraftRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        BatchedJournalDraftRequiredLocaleRule rule = new BatchedJournalDraftRequiredLocaleRule("batched journal draft needs this field");
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
