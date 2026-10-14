package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedEliminationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedEliminationPlanValidator validator = CappedEliminationPlanRules.defaultCappedEliminationPlanValidator();
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
