package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationEstimateCodePrefixRule(String prefix) implements EliminationEstimateRule {
    @Override
    public List<String> check(EliminationEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
