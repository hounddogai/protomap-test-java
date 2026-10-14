package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPaymentScheduleEntryCodePrefixRule(String prefix) implements ManualPaymentScheduleEntryRule {
    @Override
    public List<String> check(ManualPaymentScheduleEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
