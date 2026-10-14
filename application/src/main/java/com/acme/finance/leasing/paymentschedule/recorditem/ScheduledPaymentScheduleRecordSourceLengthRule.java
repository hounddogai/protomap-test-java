package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleRecordSourceLengthRule(
        int maxLength) implements ScheduledPaymentScheduleRecordRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleRecord item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
