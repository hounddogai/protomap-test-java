package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SubmissionTargetLabelLengthRule rule = new SubmissionTargetLabelLengthRule(80);
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
