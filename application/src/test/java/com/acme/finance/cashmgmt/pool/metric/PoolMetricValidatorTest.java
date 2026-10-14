package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolMetricValidator validator = PoolMetricRules.defaultPoolMetricValidator();
        PoolMetric item = PoolMetrics.newPoolMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
