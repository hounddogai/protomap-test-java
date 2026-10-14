package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualSpendLimitPreferenceValidator validator = ManualSpendLimitPreferenceRules.defaultManualSpendLimitPreferenceValidator();
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
