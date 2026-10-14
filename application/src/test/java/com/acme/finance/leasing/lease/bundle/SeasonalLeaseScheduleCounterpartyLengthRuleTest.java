package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        SeasonalLeaseScheduleCounterpartyLengthRule rule = new SeasonalLeaseScheduleCounterpartyLengthRule(1000);
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
