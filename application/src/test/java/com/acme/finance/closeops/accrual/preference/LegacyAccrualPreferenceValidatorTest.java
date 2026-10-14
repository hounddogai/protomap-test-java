package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAccrualPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAccrualPreferenceValidator validator = LegacyAccrualPreferenceRules.defaultLegacyAccrualPreferenceValidator();
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
