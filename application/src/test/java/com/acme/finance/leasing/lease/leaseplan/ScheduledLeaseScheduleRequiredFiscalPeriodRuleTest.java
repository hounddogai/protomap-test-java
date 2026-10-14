package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        ScheduledLeaseScheduleRequiredFiscalPeriodRule rule = new ScheduledLeaseScheduleRequiredFiscalPeriodRule("scheduled lease schedule needs an entry");
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
