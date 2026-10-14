package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSubmissionMetricUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PendingSubmissionMetricUpdatedAtRangeRule rule = new PendingSubmissionMetricUpdatedAtRangeRule(16, 32);
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("x", "y");
        item.setUpdatedAt(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
