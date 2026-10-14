package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalPaymentScheduleScoreCodePrefixRule(String prefix) implements GlobalPaymentScheduleScoreRule {
    @Override
    public List<String> check(GlobalPaymentScheduleScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
