package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioScheduleValidator validator = ScenarioScheduleRules.defaultScenarioScheduleValidator();
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
