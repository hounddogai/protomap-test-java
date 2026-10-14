package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentScheduleThresholdCodePrefixRule(String prefix) implements PaymentScheduleThresholdRule {
    @Override
    public List<String> check(PaymentScheduleThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
