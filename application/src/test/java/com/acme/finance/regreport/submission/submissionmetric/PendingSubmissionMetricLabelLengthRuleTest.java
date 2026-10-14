package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingSubmissionMetricLabelLengthRule rule = new PendingSubmissionMetricLabelLengthRule(64);
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
