package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionGroupCodeLengthRule rule = new SubmissionGroupCodeLengthRule(255);
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
