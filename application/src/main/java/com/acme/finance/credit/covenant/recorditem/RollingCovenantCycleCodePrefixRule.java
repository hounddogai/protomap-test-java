package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingCovenantCycleCodePrefixRule(String prefix) implements RollingCovenantCycleRule {
    @Override
    public List<String> check(RollingCovenantCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
