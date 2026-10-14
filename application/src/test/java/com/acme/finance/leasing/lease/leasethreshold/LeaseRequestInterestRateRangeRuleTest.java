package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRequestInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        LeaseRequestInterestRateRangeRule rule = new LeaseRequestInterestRateRangeRule(4.7, 2847.7);
        LeaseRequest item = LeaseRequests.newLeaseRequest("x", "y");
        item.setInterestRate(2849.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
