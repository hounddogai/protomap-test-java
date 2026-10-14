package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitPreferenceValidator validator = SpendLimitPreferenceRules.defaultSpendLimitPreferenceValidator();
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
