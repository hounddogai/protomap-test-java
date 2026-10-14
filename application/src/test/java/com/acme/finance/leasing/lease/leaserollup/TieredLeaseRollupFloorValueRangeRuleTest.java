package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLeaseRollupFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        TieredLeaseRollupFloorValueRangeRule rule = new TieredLeaseRollupFloorValueRangeRule(7.4, 3849.2);
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("x", "y");
        item.setFloorValue(3850.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
