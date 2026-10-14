package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePolicyDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        LeasePolicyDiscountRangeRule rule = new LeasePolicyDiscountRangeRule(9.5, 237.2);
        LeasePolicy item = LeasePolicies.newLeasePolicy("x", "y");
        item.setDiscount(238.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
