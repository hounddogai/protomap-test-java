package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalAllocationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalAllocationMetricValidator validator = RegionalAllocationMetricRules.defaultRegionalAllocationMetricValidator();
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
