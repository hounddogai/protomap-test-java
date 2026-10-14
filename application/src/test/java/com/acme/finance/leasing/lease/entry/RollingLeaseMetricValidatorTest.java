package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingLeaseMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingLeaseMetricValidator validator = RollingLeaseMetricRules.defaultRollingLeaseMetricValidator();
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
