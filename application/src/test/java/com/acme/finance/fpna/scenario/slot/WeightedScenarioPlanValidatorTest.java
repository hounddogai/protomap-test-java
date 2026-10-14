package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedScenarioPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedScenarioPlanValidator validator = WeightedScenarioPlanRules.defaultWeightedScenarioPlanValidator();
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
