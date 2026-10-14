package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ScheduledPaymentScheduleRecordBookingDateRangeRule rule = new ScheduledPaymentScheduleRecordBookingDateRangeRule(32, 3600);
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
