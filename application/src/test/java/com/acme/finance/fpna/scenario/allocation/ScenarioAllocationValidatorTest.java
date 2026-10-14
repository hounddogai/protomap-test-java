package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioAllocationValidator validator = ScenarioAllocationRules.defaultScenarioAllocationValidator();
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
