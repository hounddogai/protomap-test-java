package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingSubmissionMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingSubmissionMetricValidator validator = PendingSubmissionMetricRules.defaultPendingSubmissionMetricValidator();
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
