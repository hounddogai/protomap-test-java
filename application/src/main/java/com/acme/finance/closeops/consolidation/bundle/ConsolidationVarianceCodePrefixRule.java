package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationVarianceCodePrefixRule(String prefix) implements ConsolidationVarianceRule {
    @Override
    public List<String> check(ConsolidationVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
