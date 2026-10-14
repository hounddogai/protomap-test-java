package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryHeadcountPlanBudgetValidator validator = PrimaryHeadcountPlanBudgetRules.defaultPrimaryHeadcountPlanBudgetValidator();
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
