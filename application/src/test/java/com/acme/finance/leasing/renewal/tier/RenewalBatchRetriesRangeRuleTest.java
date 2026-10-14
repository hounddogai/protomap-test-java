package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalBatchRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RenewalBatchRetriesRangeRule rule = new RenewalBatchRetriesRangeRule(80, 1000);
        RenewalBatch item = RenewalBatches.newRenewalBatch("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
