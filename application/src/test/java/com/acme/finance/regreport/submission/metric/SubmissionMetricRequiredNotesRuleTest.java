package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionMetricRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        SubmissionMetricRequiredNotesRule rule = new SubmissionMetricRequiredNotesRule("submission metric needs a value");
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
