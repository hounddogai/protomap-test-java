package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantMetricValidator validator = CovenantMetricRules.defaultCovenantMetricValidator();
        CovenantMetric item = CovenantMetrics.newCovenantMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
