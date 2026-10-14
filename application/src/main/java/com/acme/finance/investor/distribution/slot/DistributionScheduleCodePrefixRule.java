package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionScheduleCodePrefixRule(String prefix) implements DistributionScheduleRule {
    @Override
    public List<String> check(DistributionSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
