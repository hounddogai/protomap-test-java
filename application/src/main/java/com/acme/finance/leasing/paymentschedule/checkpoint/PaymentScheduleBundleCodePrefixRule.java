package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentScheduleBundleCodePrefixRule(String prefix) implements PaymentScheduleBundleRule {
    @Override
    public List<String> check(PaymentScheduleBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
