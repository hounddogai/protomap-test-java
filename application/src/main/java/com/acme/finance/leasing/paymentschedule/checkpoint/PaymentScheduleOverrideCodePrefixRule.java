package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentScheduleOverrideCodePrefixRule(String prefix) implements PaymentScheduleOverrideRule {
    @Override
    public List<String> check(PaymentScheduleOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
