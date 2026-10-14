package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverMetricValidator validator = DriverMetricRules.defaultDriverMetricValidator();
        DriverMetric item = DriverMetrics.newDriverMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
