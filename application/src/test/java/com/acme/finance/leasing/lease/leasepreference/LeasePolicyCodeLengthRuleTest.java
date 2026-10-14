package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeasePolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeasePolicyCodeLengthRule rule = new LeasePolicyCodeLengthRule(86400);
        LeasePolicy item = LeasePolicies.newLeasePolicy("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
