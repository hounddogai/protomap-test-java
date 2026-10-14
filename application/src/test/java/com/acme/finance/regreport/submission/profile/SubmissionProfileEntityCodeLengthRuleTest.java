package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionProfileEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        SubmissionProfileEntityCodeLengthRule rule = new SubmissionProfileEntityCodeLengthRule(120);
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("x", "y");
        item.setEntityCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
