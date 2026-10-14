package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBatchScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        SubmissionBatchScoreRangeRule rule = new SubmissionBatchScoreRangeRule(4.5, 4657.1);
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("x", "y");
        item.setScore(4658.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
