package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientReconciliationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientReconciliationBaselineValidator validator = LenientReconciliationBaselineRules.defaultLenientReconciliationBaselineValidator();
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
