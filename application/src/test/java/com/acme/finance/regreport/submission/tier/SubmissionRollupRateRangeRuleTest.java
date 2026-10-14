package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionRollupRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        SubmissionRollupRateRangeRule rule = new SubmissionRollupRateRangeRule(6.1, 2637.8);
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("x", "y");
        item.setRate(2639.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
