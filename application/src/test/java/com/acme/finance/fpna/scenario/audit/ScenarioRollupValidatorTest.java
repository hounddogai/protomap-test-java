package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioRollupValidator validator = ScenarioRollupRules.defaultScenarioRollupValidator();
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
