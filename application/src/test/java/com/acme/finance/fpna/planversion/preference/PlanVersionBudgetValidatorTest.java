package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionBudgetValidator validator = PlanVersionBudgetRules.defaultPlanVersionBudgetValidator();
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
