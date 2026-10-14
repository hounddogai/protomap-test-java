package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionAgreementRequiredCodeRule rule = new SubmissionAgreementRequiredCodeRule("submission agreement needs an entry");
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
