package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalBatchRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RenewalBatchRegionLengthRule rule = new RenewalBatchRegionLengthRule(32);
        RenewalBatch item = RenewalBatches.newRenewalBatch("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
