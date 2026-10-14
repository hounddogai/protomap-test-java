package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPaymentScheduleRecordRules {
    private ScheduledPaymentScheduleRecordRules() {}

    public static ScheduledPaymentScheduleRecordValidator defaultScheduledPaymentScheduleRecordValidator() {
        return new ScheduledPaymentScheduleRecordValidator(
                new ArrayList<>(List.of(
                        new ScheduledPaymentScheduleRecordSourceLengthRule(1000),
                        new ScheduledPaymentScheduleRecordBookingDateRangeRule(16, 80),
                        new ScheduledPaymentScheduleRecordDiscountRangeRule(4.1, 4191.9),
                        new ScheduledPaymentScheduleRecordCodePrefixRule("REF"))));
    }
}
