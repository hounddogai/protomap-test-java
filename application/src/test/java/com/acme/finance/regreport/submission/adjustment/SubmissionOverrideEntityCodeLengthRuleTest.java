package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionOverrideEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        SubmissionOverrideEntityCodeLengthRule rule = new SubmissionOverrideEntityCodeLengthRule(32);
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
