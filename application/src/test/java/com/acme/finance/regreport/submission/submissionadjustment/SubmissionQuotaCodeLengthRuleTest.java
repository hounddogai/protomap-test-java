package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionQuotaCodeLengthRule rule = new SubmissionQuotaCodeLengthRule(120);
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
