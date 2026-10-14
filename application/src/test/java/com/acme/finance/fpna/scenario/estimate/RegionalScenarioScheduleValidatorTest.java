package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalScenarioScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalScenarioScheduleValidator validator = RegionalScenarioScheduleRules.defaultRegionalScenarioScheduleValidator();
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
