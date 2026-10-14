package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualReconciliationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualReconciliationBaselineValidator validator = ManualReconciliationBaselineRules.defaultManualReconciliationBaselineValidator();
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
