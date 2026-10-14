package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepBundleCodePrefixRule(String prefix) implements SweepBundleRule {
    @Override
    public List<String> check(SweepBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
