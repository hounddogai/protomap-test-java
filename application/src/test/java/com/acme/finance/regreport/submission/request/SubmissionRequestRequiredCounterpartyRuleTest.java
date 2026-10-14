package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionRequestRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        SubmissionRequestRequiredCounterpartyRule rule = new SubmissionRequestRequiredCounterpartyRule("submission request needs this field");
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
