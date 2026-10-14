package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionOverrideCodeLengthRule rule = new SubmissionOverrideCodeLengthRule(80);
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
