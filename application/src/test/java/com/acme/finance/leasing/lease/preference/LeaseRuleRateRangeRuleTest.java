package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRuleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LeaseRuleRateRangeRule rule = new LeaseRuleRateRangeRule(3.8, 3945.9);
        LeaseRule item = LeaseRules.newLeaseRule("x", "y");
        item.setRate(3947.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
