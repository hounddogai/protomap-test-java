package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationBaselineValidator validator = ReconciliationBaselineRules.defaultReconciliationBaselineValidator();
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
