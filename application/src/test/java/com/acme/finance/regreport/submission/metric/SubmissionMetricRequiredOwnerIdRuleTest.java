package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionMetricRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        SubmissionMetricRequiredOwnerIdRule rule = new SubmissionMetricRequiredOwnerIdRule("submission metric needs this field");
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
