package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionThresholdPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        SubmissionThresholdPhoneLengthRule rule = new SubmissionThresholdPhoneLengthRule(16);
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
