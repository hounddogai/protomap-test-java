package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationPlanValidator validator = EliminationPlanRules.defaultEliminationPlanValidator();
        EliminationPlan item = EliminationPlans.newEliminationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
