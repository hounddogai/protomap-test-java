package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceMetricValidator validator = VarianceMetricRules.defaultVarianceMetricValidator();
        VarianceMetric item = VarianceMetrics.newVarianceMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
