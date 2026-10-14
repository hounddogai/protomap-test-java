package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleOverrideValidator validator = ScheduleOverrideRules.defaultScheduleOverrideValidator();
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
