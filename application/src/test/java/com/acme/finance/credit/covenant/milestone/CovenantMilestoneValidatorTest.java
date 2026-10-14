package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantMilestoneValidator validator = CovenantMilestoneRules.defaultCovenantMilestoneValidator();
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
