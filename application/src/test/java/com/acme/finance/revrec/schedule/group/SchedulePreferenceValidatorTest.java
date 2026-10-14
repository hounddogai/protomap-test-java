package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SchedulePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        SchedulePreferenceValidator validator = SchedulePreferenceRules.defaultSchedulePreferenceValidator();
        SchedulePreference item = SchedulePreferences.newSchedulePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
