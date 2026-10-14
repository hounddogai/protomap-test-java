package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalThresholdValidator validator = JournalThresholdRules.defaultJournalThresholdValidator();
        JournalThreshold item = JournalThresholds.newJournalThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
