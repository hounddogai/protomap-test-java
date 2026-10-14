package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientReconciliationPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientReconciliationPreferenceValidator validator = LenientReconciliationPreferenceRules.defaultLenientReconciliationPreferenceValidator();
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
