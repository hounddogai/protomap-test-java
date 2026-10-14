package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseWindowExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LeaseWindowExposureRangeRule rule = new LeaseWindowExposureRangeRule(6.2, 412.1);
        LeaseWindow item = LeaseWindows.newLeaseWindow("x", "y");
        item.setExposure(413.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
