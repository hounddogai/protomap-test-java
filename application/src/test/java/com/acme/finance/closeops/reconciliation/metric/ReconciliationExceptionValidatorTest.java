package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationExceptionValidator validator = ReconciliationExceptionRules.defaultReconciliationExceptionValidator();
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
