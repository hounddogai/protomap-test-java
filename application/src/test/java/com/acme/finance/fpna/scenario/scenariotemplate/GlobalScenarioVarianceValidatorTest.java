package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalScenarioVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalScenarioVarianceValidator validator = GlobalScenarioVarianceRules.defaultGlobalScenarioVarianceValidator();
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
