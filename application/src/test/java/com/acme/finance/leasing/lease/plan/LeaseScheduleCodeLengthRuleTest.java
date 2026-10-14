package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseScheduleCodeLengthRule rule = new LeaseScheduleCodeLengthRule(32);
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
