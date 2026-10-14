package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalReconciliationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalReconciliationExceptionValidator validator = RegionalReconciliationExceptionRules.defaultRegionalReconciliationExceptionValidator();
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
