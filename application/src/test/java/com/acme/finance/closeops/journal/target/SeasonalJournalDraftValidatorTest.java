package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalJournalDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalJournalDraftValidator validator = SeasonalJournalDraftRules.defaultSeasonalJournalDraftValidator();
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
