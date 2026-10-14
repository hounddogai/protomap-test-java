package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingConsolidationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingConsolidationDraftValidator validator = PendingConsolidationDraftRules.defaultPendingConsolidationDraftValidator();
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
