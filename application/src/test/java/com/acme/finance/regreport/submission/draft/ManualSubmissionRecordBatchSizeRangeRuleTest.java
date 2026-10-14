package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualSubmissionRecordBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ManualSubmissionRecordBatchSizeRangeRule rule = new ManualSubmissionRecordBatchSizeRangeRule(255, 3600);
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
