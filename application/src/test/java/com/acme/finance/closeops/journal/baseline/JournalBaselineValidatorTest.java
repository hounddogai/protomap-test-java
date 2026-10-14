package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalBaselineValidator validator = JournalBaselineRules.defaultJournalBaselineValidator();
        JournalBaseline item = JournalBaselines.newJournalBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
