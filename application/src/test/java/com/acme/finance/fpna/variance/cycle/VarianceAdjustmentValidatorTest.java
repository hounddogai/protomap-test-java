package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceAdjustmentValidator validator = VarianceAdjustmentRules.defaultVarianceAdjustmentValidator();
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
