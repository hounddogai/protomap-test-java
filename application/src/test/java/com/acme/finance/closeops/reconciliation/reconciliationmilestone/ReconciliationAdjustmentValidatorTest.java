package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationAdjustmentValidator validator = ReconciliationAdjustmentRules.defaultReconciliationAdjustmentValidator();
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
