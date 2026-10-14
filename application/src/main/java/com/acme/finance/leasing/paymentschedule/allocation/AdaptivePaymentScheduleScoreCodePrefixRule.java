package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptivePaymentScheduleScoreCodePrefixRule(String prefix) implements AdaptivePaymentScheduleScoreRule {
    @Override
    public List<String> check(AdaptivePaymentScheduleScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
