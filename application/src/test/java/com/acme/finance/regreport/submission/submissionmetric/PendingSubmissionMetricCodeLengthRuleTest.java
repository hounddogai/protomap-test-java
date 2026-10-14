package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingSubmissionMetricCodeLengthRule rule = new PendingSubmissionMetricCodeLengthRule(80);
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
