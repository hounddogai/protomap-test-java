package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentScheduleExceptionCodePrefixRule(String prefix) implements PaymentScheduleExceptionRule {
    @Override
    public List<String> check(PaymentScheduleException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
