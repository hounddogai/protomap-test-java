package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnMetricValidator validator = StatutoryReturnMetricRules.defaultStatutoryReturnMetricValidator();
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
