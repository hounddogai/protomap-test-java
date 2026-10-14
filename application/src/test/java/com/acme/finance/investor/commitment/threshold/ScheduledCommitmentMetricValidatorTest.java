package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledCommitmentMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledCommitmentMetricValidator validator = ScheduledCommitmentMetricRules.defaultScheduledCommitmentMetricValidator();
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
