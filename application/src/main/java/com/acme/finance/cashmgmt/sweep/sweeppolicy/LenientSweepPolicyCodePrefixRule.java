package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientSweepPolicyCodePrefixRule(String prefix) implements LenientSweepPolicyRule {
    @Override
    public List<String> check(LenientSweepPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
