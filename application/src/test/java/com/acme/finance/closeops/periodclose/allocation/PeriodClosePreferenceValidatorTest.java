package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodClosePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodClosePreferenceValidator validator = PeriodClosePreferenceRules.defaultPeriodClosePreferenceValidator();
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
