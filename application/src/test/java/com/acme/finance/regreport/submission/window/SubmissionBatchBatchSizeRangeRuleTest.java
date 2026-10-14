package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBatchBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        SubmissionBatchBatchSizeRangeRule rule = new SubmissionBatchBatchSizeRangeRule(16, 1000);
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
