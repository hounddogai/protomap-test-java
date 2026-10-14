package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeasePolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LeasePolicyRequiredNameRule rule = new LeasePolicyRequiredNameRule("lease policy needs a value");
        LeasePolicy item = LeasePolicies.newLeasePolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
