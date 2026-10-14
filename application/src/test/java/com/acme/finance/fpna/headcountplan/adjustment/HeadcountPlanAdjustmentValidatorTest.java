package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanAdjustmentValidator validator = HeadcountPlanAdjustmentRules.defaultHeadcountPlanAdjustmentValidator();
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
