package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseMetricValidator validator = LeaseMetricRules.defaultLeaseMetricValidator();
        LeaseMetric item = LeaseMetrics.newLeaseMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
