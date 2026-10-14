package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionProfileRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        SubmissionProfileRequiredEntityCodeRule rule = new SubmissionProfileRequiredEntityCodeRule("submission profile needs an entry");
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
