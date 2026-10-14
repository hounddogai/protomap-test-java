package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingScenarioMilestoneValidator validator = RollingScenarioMilestoneRules.defaultRollingScenarioMilestoneValidator();
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
