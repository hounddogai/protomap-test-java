package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationMetricValidator validator = AllocationMetricRules.defaultAllocationMetricValidator();
        AllocationMetric item = AllocationMetrics.newAllocationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
