package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseThresholdGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LeaseThresholdGlAccountLengthRule rule = new LeaseThresholdGlAccountLengthRule(16);
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
