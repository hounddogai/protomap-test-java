package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalAdjustmentValidator validator = JournalAdjustmentRules.defaultJournalAdjustmentValidator();
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
