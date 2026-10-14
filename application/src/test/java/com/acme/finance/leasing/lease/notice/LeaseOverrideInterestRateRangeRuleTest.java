package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseOverrideInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        LeaseOverrideInterestRateRangeRule rule = new LeaseOverrideInterestRateRangeRule(1.4, 456.2);
        LeaseOverride item = LeaseOverrides.newLeaseOverride("x", "y");
        item.setInterestRate(457.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
