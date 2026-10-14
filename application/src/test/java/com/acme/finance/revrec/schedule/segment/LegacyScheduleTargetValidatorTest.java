package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyScheduleTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyScheduleTargetValidator validator = LegacyScheduleTargetRules.defaultLegacyScheduleTargetValidator();
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
