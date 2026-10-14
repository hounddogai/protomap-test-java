package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionMetricCodeLengthRule rule = new SubmissionMetricCodeLengthRule(255);
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
