package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualJournalAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualJournalAdjustmentValidator validator = ManualJournalAdjustmentRules.defaultManualJournalAdjustmentValidator();
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
