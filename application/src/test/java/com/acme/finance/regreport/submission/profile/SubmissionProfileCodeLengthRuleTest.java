package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionProfileCodeLengthRule rule = new SubmissionProfileCodeLengthRule(3600);
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
