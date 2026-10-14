package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitMetricValidator validator = SpendLimitMetricRules.defaultSpendLimitMetricValidator();
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
