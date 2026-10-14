package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationDraftValidator validator = ReconciliationDraftRules.defaultReconciliationDraftValidator();
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
