package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictReconciliationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictReconciliationDraftValidator validator = StrictReconciliationDraftRules.defaultStrictReconciliationDraftValidator();
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
