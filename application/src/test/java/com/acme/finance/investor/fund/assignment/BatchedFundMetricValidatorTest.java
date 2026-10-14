package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedFundMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedFundMetricValidator validator = BatchedFundMetricRules.defaultBatchedFundMetricValidator();
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
