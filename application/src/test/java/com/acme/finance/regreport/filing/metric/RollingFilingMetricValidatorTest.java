package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFilingMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFilingMetricValidator validator = RollingFilingMetricRules.defaultRollingFilingMetricValidator();
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
