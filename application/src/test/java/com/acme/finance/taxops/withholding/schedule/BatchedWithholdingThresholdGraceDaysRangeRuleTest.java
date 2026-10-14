package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingThresholdGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        BatchedWithholdingThresholdGraceDaysRangeRule rule = new BatchedWithholdingThresholdGraceDaysRangeRule(64, 80);
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("x", "y");
        item.setGraceDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
