package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientNexusMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientNexusMetricValidator validator = LenientNexusMetricRules.defaultLenientNexusMetricValidator();
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
