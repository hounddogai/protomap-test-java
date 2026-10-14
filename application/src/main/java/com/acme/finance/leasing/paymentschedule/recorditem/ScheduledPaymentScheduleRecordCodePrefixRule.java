package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledPaymentScheduleRecordCodePrefixRule(
        String prefix) implements ScheduledPaymentScheduleRecordRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
