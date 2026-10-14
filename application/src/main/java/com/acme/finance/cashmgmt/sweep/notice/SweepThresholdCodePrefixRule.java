package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepThresholdCodePrefixRule(String prefix) implements SweepThresholdRule {
    @Override
    public List<String> check(SweepThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
