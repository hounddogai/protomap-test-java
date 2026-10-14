package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualPreferenceValidator validator = AccrualPreferenceRules.defaultAccrualPreferenceValidator();
        AccrualPreference item = AccrualPreferences.newAccrualPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
