package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLeaseScheduleRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        GlobalLeaseScheduleRequiredContactEmailRule rule = new GlobalLeaseScheduleRequiredContactEmailRule("global lease schedule needs this field");
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
