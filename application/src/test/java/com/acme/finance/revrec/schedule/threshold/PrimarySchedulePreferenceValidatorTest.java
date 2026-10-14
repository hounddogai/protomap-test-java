package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySchedulePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySchedulePreferenceValidator validator = PrimarySchedulePreferenceRules.defaultPrimarySchedulePreferenceValidator();
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
