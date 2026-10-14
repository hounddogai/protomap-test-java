package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLeaseEstimateSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        TieredLeaseEstimateSourceLengthRule rule = new TieredLeaseEstimateSourceLengthRule(86400);
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("x", "y");
        item.setSource("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
