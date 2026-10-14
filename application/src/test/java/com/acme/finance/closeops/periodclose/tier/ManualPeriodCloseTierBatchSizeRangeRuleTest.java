package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ManualPeriodCloseTierBatchSizeRangeRule rule = new ManualPeriodCloseTierBatchSizeRangeRule(16, 32);
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("x", "y");
        item.setBatchSize(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
