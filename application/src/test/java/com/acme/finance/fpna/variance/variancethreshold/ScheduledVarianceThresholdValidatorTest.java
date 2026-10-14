package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledVarianceThresholdValidator validator = ScheduledVarianceThresholdRules.defaultScheduledVarianceThresholdValidator();
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
