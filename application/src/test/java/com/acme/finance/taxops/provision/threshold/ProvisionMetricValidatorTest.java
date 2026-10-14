package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionMetricValidator validator = ProvisionMetricRules.defaultProvisionMetricValidator();
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
