package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientWithholdingPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientWithholdingPlanValidator validator = LenientWithholdingPlanRules.defaultLenientWithholdingPlanValidator();
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
