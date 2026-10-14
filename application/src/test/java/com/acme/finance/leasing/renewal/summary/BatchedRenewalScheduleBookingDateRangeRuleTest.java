package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRenewalScheduleBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        BatchedRenewalScheduleBookingDateRangeRule rule = new BatchedRenewalScheduleBookingDateRangeRule(120, 255);
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
