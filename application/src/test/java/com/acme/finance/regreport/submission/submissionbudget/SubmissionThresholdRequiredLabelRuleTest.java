package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SubmissionThresholdRequiredLabelRule rule = new SubmissionThresholdRequiredLabelRule("submission threshold needs this field");
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
