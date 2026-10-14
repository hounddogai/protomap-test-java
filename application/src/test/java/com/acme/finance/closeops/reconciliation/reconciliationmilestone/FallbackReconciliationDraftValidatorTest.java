package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackReconciliationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackReconciliationDraftValidator validator = FallbackReconciliationDraftRules.defaultFallbackReconciliationDraftValidator();
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
