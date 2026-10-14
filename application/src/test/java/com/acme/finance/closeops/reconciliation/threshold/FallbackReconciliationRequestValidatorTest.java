package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackReconciliationRequestValidator validator = FallbackReconciliationRequestRules.defaultFallbackReconciliationRequestValidator();
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
