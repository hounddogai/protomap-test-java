package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledLimitBreachEntryCodePrefixRule(String prefix) implements ScheduledLimitBreachEntryRule {
    @Override
    public List<String> check(ScheduledLimitBreachEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
