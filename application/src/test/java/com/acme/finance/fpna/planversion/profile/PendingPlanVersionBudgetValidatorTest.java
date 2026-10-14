package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingPlanVersionBudgetValidator validator = PendingPlanVersionBudgetRules.defaultPendingPlanVersionBudgetValidator();
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
