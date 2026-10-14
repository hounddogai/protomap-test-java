package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePolicyRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LeasePolicyRateRangeRule rule = new LeasePolicyRateRangeRule(9.6, 566.3);
        LeasePolicy item = LeasePolicies.newLeasePolicy("x", "y");
        item.setRate(567.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
