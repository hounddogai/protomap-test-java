package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepTargetCodePrefixRule(String prefix) implements SweepTargetRule {
    @Override
    public List<String> check(SweepTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
