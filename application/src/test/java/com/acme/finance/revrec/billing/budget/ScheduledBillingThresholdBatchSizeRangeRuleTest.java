package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBillingThresholdBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ScheduledBillingThresholdBatchSizeRangeRule rule = new ScheduledBillingThresholdBatchSizeRangeRule(64, 3600);
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
