package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SubmissionThresholdLabelLengthRule rule = new SubmissionThresholdLabelLengthRule(32);
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
