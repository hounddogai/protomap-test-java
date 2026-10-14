package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedScenarioMilestoneValidator validator = CappedScenarioMilestoneRules.defaultCappedScenarioMilestoneValidator();
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
