package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRollupMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        LeaseRollupMinimumRangeRule rule = new LeaseRollupMinimumRangeRule(8.8, 4221.0);
        LeaseRollup item = LeaseRollups.newLeaseRollup("x", "y");
        item.setMinimum(4222.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
