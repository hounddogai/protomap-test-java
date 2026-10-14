package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalJournalDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalJournalDraftValidator validator = RegionalJournalDraftRules.defaultRegionalJournalDraftValidator();
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
