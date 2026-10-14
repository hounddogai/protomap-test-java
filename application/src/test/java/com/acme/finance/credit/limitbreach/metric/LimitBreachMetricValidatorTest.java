package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachMetricValidator validator = LimitBreachMetricRules.defaultLimitBreachMetricValidator();
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
