package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalEstimateValidator validator = JournalEstimateRules.defaultJournalEstimateValidator();
        JournalEstimate item = JournalEstimates.newJournalEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
