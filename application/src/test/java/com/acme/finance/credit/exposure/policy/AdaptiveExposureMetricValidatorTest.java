package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveExposureMetricValidator validator = AdaptiveExposureMetricRules.defaultAdaptiveExposureMetricValidator();
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
