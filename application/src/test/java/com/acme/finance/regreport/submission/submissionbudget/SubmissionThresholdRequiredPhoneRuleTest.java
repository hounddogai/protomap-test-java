package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionThresholdRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        SubmissionThresholdRequiredPhoneRule rule = new SubmissionThresholdRequiredPhoneRule("submission threshold needs a value");
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
