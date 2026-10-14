package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingSubmissionMetricRequiredLabelRule rule = new PendingSubmissionMetricRequiredLabelRule("pending submission metric needs an entry");
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
