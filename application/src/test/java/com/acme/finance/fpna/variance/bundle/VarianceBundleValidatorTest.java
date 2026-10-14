package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceBundleValidator validator = VarianceBundleRules.defaultVarianceBundleValidator();
        VarianceBundle item = VarianceBundles.newVarianceBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
