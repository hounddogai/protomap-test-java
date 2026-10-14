package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionTargetCodeLengthRule rule = new SubmissionTargetCodeLengthRule(120);
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
