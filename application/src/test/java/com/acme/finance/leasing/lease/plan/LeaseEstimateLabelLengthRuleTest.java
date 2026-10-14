package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseEstimateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LeaseEstimateLabelLengthRule rule = new LeaseEstimateLabelLengthRule(86400);
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
