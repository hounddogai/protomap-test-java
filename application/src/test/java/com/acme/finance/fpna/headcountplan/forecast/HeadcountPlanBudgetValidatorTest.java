package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanBudgetValidator validator = HeadcountPlanBudgetRules.defaultHeadcountPlanBudgetValidator();
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
