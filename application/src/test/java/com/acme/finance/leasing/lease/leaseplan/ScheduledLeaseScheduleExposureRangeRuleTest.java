package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ScheduledLeaseScheduleExposureRangeRule rule = new ScheduledLeaseScheduleExposureRangeRule(1.5, 1896.5);
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("x", "y");
        item.setExposure(1898.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
