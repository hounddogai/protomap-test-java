package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        SeasonalLeaseScheduleRateRangeRule rule = new SeasonalLeaseScheduleRateRangeRule(1.1, 1591.9);
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("x", "y");
        item.setRate(1593.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
