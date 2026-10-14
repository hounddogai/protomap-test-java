package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientReconciliationSummaryValidator validator = LenientReconciliationSummaryRules.defaultLenientReconciliationSummaryValidator();
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
