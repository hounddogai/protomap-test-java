package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        StandalonePriceAdjustmentBatchSizeRangeRule rule = new StandalonePriceAdjustmentBatchSizeRangeRule(16, 3600);
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
