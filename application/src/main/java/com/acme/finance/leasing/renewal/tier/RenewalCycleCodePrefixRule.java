package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RenewalCycleCodePrefixRule(String prefix) implements RenewalCycleRule {
    @Override
    public List<String> check(RenewalCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
