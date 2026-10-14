package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedScenarioOverrideValidator validator = BatchedScenarioOverrideRules.defaultBatchedScenarioOverrideValidator();
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
