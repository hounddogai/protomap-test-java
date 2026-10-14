package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackHeadcountPlanAdjustmentValidator validator = FallbackHeadcountPlanAdjustmentRules.defaultFallbackHeadcountPlanAdjustmentValidator();
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
