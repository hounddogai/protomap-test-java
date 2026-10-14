package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRuleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LeaseRuleTenorDaysRangeRule rule = new LeaseRuleTenorDaysRangeRule(64, 255);
        LeaseRule item = LeaseRules.newLeaseRule("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
