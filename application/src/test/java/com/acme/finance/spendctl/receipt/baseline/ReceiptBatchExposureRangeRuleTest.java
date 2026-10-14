package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBatchExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ReceiptBatchExposureRangeRule rule = new ReceiptBatchExposureRangeRule(2.3, 195.9);
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("x", "y");
        item.setExposure(197.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
