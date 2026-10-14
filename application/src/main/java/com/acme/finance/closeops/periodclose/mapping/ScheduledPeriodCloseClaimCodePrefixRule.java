package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledPeriodCloseClaimCodePrefixRule(String prefix) implements ScheduledPeriodCloseClaimRule {
    @Override
    public List<String> check(ScheduledPeriodCloseClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
