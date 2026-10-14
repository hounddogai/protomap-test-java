package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SubmissionRequestRequiredTitleRule rule = new SubmissionRequestRequiredTitleRule("submission request needs an entry");
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
