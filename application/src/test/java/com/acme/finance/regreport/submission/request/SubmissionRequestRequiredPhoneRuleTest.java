package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionRequestRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        SubmissionRequestRequiredPhoneRule rule = new SubmissionRequestRequiredPhoneRule("submission request needs a value");
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
