package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        DeferralAdjustmentBatchSizeRangeRule rule = new DeferralAdjustmentBatchSizeRangeRule(16, 3600);
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
