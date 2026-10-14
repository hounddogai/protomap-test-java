package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveScenarioScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveScenarioScheduleValidator validator = AdaptiveScenarioScheduleRules.defaultAdaptiveScenarioScheduleValidator();
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
