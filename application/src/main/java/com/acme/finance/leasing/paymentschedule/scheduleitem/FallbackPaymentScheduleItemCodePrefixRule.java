package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackPaymentScheduleItemCodePrefixRule(String prefix) implements FallbackPaymentScheduleItemRule {
    @Override
    public List<String> check(FallbackPaymentScheduleItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
