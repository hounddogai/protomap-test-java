package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRollupDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        LeaseRollupDurationMinutesRangeRule rule = new LeaseRollupDurationMinutesRangeRule(80, 1000);
        LeaseRollup item = LeaseRollups.newLeaseRollup("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
