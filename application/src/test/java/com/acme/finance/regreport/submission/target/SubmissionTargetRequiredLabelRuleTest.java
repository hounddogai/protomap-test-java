package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SubmissionTargetRequiredLabelRule rule = new SubmissionTargetRequiredLabelRule("submission target needs an entry");
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
