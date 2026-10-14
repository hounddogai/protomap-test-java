package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledSweepPolicyCodePrefixRule(String prefix) implements ScheduledSweepPolicyRule {
    @Override
    public List<String> check(ScheduledSweepPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
