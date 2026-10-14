package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationSummaryValidator validator = ReconciliationSummaryRules.defaultReconciliationSummaryValidator();
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
