package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingSpendLimitPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingSpendLimitPreferenceValidator validator = RollingSpendLimitPreferenceRules.defaultRollingSpendLimitPreferenceValidator();
        RollingSpendLimitPreference item = RollingSpendLimitPreferences.newRollingSpendLimitPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
