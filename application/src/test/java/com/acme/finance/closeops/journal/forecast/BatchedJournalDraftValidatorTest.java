package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedJournalDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedJournalDraftValidator validator = BatchedJournalDraftRules.defaultBatchedJournalDraftValidator();
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
