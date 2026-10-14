package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentSchedulePolicyCodePrefixRule(String prefix) implements PaymentSchedulePolicyRule {
    @Override
    public List<String> check(PaymentSchedulePolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
