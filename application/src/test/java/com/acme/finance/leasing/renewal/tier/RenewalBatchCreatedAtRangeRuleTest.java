package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalBatchCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RenewalBatchCreatedAtRangeRule rule = new RenewalBatchCreatedAtRangeRule(80, 120);
        RenewalBatch item = RenewalBatches.newRenewalBatch("x", "y");
        item.setCreatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
