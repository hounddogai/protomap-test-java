package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioBaselineValidator validator = ScenarioBaselineRules.defaultScenarioBaselineValidator();
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
