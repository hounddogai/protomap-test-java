package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePolicyMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LeasePolicyMarginRangeRule rule = new LeasePolicyMarginRangeRule(2.9, 4464.7);
        LeasePolicy item = LeasePolicies.newLeasePolicy("x", "y");
        item.setMargin(4466.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
