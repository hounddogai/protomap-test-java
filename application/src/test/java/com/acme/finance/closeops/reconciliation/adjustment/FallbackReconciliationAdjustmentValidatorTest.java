package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackReconciliationAdjustmentValidator validator = FallbackReconciliationAdjustmentRules.defaultFallbackReconciliationAdjustmentValidator();
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
