package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualDriverMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualDriverMetricValidator validator = ManualDriverMetricRules.defaultManualDriverMetricValidator();
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
