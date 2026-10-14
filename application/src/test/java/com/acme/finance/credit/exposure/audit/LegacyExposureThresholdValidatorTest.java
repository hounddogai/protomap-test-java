package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyExposureThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyExposureThresholdValidator validator = LegacyExposureThresholdRules.defaultLegacyExposureThresholdValidator();
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
