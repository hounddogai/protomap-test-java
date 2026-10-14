package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseRollupGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ManualLeaseRollupGraceDaysRangeRule rule = new ManualLeaseRollupGraceDaysRangeRule(64, 255);
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
