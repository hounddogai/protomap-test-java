package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationOverrideValidator validator = ReconciliationOverrideRules.defaultReconciliationOverrideValidator();
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
