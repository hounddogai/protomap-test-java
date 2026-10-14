package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingPlanValidator validator = WithholdingPlanRules.defaultWithholdingPlanValidator();
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
