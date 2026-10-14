package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalLeaseScheduleRequiredCodeRule rule = new SeasonalLeaseScheduleRequiredCodeRule("seasonal lease schedule needs this field");
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
