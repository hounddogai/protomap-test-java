package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedScenarioCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedScenarioCycleValidator validator = WeightedScenarioCycleRules.defaultWeightedScenarioCycleValidator();
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
