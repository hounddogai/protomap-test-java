package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionTargetRequiredCodeRule rule = new SubmissionTargetRequiredCodeRule("submission target needs a value");
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
