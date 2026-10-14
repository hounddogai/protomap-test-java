package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseScheduleRequiredCodeRule rule = new LeaseScheduleRequiredCodeRule("lease schedule needs this field");
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
