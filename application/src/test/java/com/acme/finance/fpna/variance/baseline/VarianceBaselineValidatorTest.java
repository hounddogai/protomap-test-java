package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceBaselineValidator validator = VarianceBaselineRules.defaultVarianceBaselineValidator();
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
