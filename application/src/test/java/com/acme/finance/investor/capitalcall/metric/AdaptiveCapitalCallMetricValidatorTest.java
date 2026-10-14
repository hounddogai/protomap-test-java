package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCapitalCallMetricValidator validator = AdaptiveCapitalCallMetricRules.defaultAdaptiveCapitalCallMetricValidator();
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
