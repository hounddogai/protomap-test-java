package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeasePolicyNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingLeasePolicyNameLengthRule rule = new PendingLeasePolicyNameLengthRule(16);
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
