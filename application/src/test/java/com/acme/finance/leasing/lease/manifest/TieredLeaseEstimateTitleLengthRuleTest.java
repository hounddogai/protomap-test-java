package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLeaseEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredLeaseEstimateTitleLengthRule rule = new TieredLeaseEstimateTitleLengthRule(3600);
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
