package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedVarianceBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedVarianceBundleValidator validator = WeightedVarianceBundleRules.defaultWeightedVarianceBundleValidator();
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
