package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingScheduleBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        WithholdingScheduleBookingDateRangeRule rule = new WithholdingScheduleBookingDateRangeRule(1000, 3600);
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
