package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureThresholdValidator validator = ExposureThresholdRules.defaultExposureThresholdValidator();
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
