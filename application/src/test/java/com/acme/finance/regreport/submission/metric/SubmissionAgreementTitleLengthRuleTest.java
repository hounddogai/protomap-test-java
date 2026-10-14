package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SubmissionAgreementTitleLengthRule rule = new SubmissionAgreementTitleLengthRule(255);
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
