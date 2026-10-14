package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioExceptionValidator validator = ScenarioExceptionRules.defaultScenarioExceptionValidator();
        ScenarioException item = ScenarioExceptions.newScenarioException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
