package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepTierCodePrefixRule(String prefix) implements SweepTierRule {
    @Override
    public List<String> check(SweepTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
