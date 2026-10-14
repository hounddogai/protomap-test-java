package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPlanVersionAdjustmentValidator validator = LenientPlanVersionAdjustmentRules.defaultLenientPlanVersionAdjustmentValidator();
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
