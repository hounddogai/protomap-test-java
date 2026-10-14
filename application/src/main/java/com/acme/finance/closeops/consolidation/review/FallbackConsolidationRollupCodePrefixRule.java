package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackConsolidationRollupCodePrefixRule(String prefix) implements FallbackConsolidationRollupRule {
    @Override
    public List<String> check(FallbackConsolidationRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
