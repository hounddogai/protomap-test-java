package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedCovenantTierCodePrefixRule(String prefix) implements WeightedCovenantTierRule {
    @Override
    public List<String> check(WeightedCovenantTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
