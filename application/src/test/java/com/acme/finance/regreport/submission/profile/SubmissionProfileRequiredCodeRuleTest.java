package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionProfileRequiredCodeRule rule = new SubmissionProfileRequiredCodeRule("submission profile needs this field");
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
