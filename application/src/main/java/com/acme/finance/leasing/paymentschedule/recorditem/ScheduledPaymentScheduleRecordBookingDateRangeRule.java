package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleRecordBookingDateRangeRule(
        int min,
        int max) implements ScheduledPaymentScheduleRecordRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleRecord item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
