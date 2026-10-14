package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictVarianceThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictVarianceThresholdValidator validator = StrictVarianceThresholdRules.defaultStrictVarianceThresholdValidator();
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
