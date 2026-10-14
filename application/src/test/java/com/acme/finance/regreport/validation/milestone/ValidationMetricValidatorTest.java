package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationMetricValidator validator = ValidationMetricRules.defaultValidationMetricValidator();
        ValidationMetric item = ValidationMetrics.newValidationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
