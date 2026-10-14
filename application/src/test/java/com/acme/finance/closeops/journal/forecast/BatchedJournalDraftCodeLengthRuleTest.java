package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedJournalDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedJournalDraftCodeLengthRule rule = new BatchedJournalDraftCodeLengthRule(120);
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
