package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        ScheduledLeaseScheduleCategoryLengthRule rule = new ScheduledLeaseScheduleCategoryLengthRule(3600);
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
