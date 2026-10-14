package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBatchExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LimitBreachBatchExposureRangeRule rule = new LimitBreachBatchExposureRangeRule(7.5, 2183.3);
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("x", "y");
        item.setExposure(2184.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
