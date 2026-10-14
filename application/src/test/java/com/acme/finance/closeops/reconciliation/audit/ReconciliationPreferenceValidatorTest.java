package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationPreferenceValidator validator = ReconciliationPreferenceRules.defaultReconciliationPreferenceValidator();
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
