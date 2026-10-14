package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedLeaseRuleGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        WeightedLeaseRuleGraceDaysRangeRule rule = new WeightedLeaseRuleGraceDaysRangeRule(32, 86400);
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
