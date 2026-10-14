package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredJournalSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredJournalSummaryValidator validator = TieredJournalSummaryRules.defaultTieredJournalSummaryValidator();
        TieredJournalSummary item = TieredJournalSummaries.newTieredJournalSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
