package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentSchedulePreferenceCodePrefixRule(String prefix) implements PaymentSchedulePreferenceRule {
    @Override
    public List<String> check(PaymentSchedulePreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
