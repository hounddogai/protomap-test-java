package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionTargetValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        SubmissionTargetValueDateRangeRule rule = new SubmissionTargetValueDateRangeRule(64, 80);
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
