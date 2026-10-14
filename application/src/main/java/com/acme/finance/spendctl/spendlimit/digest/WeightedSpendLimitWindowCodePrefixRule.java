package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedSpendLimitWindowCodePrefixRule(String prefix) implements WeightedSpendLimitWindowRule {
    @Override
    public List<String> check(WeightedSpendLimitWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
