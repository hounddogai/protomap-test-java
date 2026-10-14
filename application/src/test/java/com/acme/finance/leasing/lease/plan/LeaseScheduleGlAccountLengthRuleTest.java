package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScheduleGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LeaseScheduleGlAccountLengthRule rule = new LeaseScheduleGlAccountLengthRule(86400);
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
