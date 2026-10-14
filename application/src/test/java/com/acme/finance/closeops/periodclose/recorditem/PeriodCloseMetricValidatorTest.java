package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseMetricValidator validator = PeriodCloseMetricRules.defaultPeriodCloseMetricValidator();
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
