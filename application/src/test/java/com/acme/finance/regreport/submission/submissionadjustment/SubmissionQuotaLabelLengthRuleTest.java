package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionQuotaLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SubmissionQuotaLabelLengthRule rule = new SubmissionQuotaLabelLengthRule(16);
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
