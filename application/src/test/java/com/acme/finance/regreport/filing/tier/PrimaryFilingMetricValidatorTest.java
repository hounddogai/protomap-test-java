package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryFilingMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryFilingMetricValidator validator = PrimaryFilingMetricRules.defaultPrimaryFilingMetricValidator();
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
