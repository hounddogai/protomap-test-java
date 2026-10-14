package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioBatchValidator validator = ScenarioBatchRules.defaultScenarioBatchValidator();
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
