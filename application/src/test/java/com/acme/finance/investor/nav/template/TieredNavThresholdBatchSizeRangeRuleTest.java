package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNavThresholdBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        TieredNavThresholdBatchSizeRangeRule rule = new TieredNavThresholdBatchSizeRangeRule(80, 86400);
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
