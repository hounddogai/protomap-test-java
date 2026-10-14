package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepGroupCodePrefixRule(String prefix) implements SweepGroupRule {
    @Override
    public List<String> check(SweepGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
