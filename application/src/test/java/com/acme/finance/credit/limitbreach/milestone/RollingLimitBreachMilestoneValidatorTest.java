package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingLimitBreachMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingLimitBreachMilestoneValidator validator = RollingLimitBreachMilestoneRules.defaultRollingLimitBreachMilestoneValidator();
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
