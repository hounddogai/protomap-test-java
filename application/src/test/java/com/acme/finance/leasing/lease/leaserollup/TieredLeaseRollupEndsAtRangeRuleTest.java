package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLeaseRollupEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        TieredLeaseRollupEndsAtRangeRule rule = new TieredLeaseRollupEndsAtRangeRule(16, 120);
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("x", "y");
        item.setEndsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
