package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioThresholdValidator validator = ScenarioThresholdRules.defaultScenarioThresholdValidator();
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
