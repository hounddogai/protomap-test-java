package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        SeasonalLeaseScheduleRetriesRangeRule rule = new SeasonalLeaseScheduleRetriesRangeRule(32, 120);
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("x", "y");
        item.setRetries(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
