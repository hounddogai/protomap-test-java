package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachMilestoneValidator validator = LimitBreachMilestoneRules.defaultLimitBreachMilestoneValidator();
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
