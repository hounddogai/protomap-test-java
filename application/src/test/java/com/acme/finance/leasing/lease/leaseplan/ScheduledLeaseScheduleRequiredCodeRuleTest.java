package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledLeaseScheduleRequiredCodeRule rule = new ScheduledLeaseScheduleRequiredCodeRule("scheduled lease schedule needs this field");
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
