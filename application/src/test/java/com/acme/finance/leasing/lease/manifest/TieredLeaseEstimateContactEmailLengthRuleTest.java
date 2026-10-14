package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLeaseEstimateContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        TieredLeaseEstimateContactEmailLengthRule rule = new TieredLeaseEstimateContactEmailLengthRule(3600);
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
