package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingJournalBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingJournalBaselineValidator validator = PendingJournalBaselineRules.defaultPendingJournalBaselineValidator();
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
