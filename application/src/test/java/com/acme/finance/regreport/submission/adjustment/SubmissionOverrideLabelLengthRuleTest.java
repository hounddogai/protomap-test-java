package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SubmissionOverrideLabelLengthRule rule = new SubmissionOverrideLabelLengthRule(32);
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
