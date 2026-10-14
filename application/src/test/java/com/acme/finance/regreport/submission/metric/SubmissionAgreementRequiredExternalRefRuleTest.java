package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAgreementRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        SubmissionAgreementRequiredExternalRefRule rule = new SubmissionAgreementRequiredExternalRefRule("submission agreement needs an entry");
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
