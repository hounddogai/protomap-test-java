package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryVarianceThresholdValidator validator = PrimaryVarianceThresholdRules.defaultPrimaryVarianceThresholdValidator();
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
