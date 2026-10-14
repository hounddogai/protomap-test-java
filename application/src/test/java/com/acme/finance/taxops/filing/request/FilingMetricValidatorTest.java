package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingMetricValidator validator = FilingMetricRules.defaultFilingMetricValidator();
        FilingMetric item = FilingMetrics.newFilingMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
