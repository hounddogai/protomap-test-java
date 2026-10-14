package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackSweepOverrideCodePrefixRule(String prefix) implements FallbackSweepOverrideRule {
    @Override
    public List<String> check(FallbackSweepOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
