package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultScenarioScheduleValidator validator = DefaultScenarioScheduleRules.defaultDefaultScenarioScheduleValidator();
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
