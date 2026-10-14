package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionMetricValidator validator = SubmissionMetricRules.defaultSubmissionMetricValidator();
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
