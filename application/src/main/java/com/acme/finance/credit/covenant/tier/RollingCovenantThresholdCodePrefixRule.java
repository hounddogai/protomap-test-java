package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingCovenantThresholdCodePrefixRule(String prefix) implements RollingCovenantThresholdRule {
    @Override
    public List<String> check(RollingCovenantThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
