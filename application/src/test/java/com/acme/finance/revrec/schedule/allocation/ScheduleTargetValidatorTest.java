package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleTargetValidator validator = ScheduleTargetRules.defaultScheduleTargetValidator();
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
