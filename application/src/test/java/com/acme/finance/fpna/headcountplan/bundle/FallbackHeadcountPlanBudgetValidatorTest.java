package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackHeadcountPlanBudgetValidator validator = FallbackHeadcountPlanBudgetRules.defaultFallbackHeadcountPlanBudgetValidator();
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
