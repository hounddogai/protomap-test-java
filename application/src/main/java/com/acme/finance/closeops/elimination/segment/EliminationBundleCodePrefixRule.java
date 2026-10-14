package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationBundleCodePrefixRule(String prefix) implements EliminationBundleRule {
    @Override
    public List<String> check(EliminationBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
