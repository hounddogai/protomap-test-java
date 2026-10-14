package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRollupExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LeaseRollupExposureRangeRule rule = new LeaseRollupExposureRangeRule(8.6, 1135.0);
        LeaseRollup item = LeaseRollups.newLeaseRollup("x", "y");
        item.setExposure(1136.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
