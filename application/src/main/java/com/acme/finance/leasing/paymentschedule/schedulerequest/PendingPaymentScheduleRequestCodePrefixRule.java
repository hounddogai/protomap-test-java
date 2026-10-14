package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingPaymentScheduleRequestCodePrefixRule(String prefix) implements PendingPaymentScheduleRequestRule {
    @Override
    public List<String> check(PendingPaymentScheduleRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
