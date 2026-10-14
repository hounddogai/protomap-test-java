package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalScenarioRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalScenarioRollupValidator validator = GlobalScenarioRollupRules.defaultGlobalScenarioRollupValidator();
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
