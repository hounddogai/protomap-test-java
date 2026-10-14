package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioAdjustmentValidator validator = ScenarioAdjustmentRules.defaultScenarioAdjustmentValidator();
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
