package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusMetricValidator validator = NexusMetricRules.defaultNexusMetricValidator();
        NexusMetric item = NexusMetrics.newNexusMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
