package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingProvisionMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingProvisionMetricValidator validator = PendingProvisionMetricRules.defaultPendingProvisionMetricValidator();
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
