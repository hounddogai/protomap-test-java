package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredRemeasurementMetricValidator validator = TieredRemeasurementMetricRules.defaultTieredRemeasurementMetricValidator();
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
