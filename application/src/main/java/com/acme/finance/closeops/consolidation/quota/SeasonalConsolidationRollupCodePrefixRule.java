package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalConsolidationRollupCodePrefixRule(String prefix) implements SeasonalConsolidationRollupRule {
    @Override
    public List<String> check(SeasonalConsolidationRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
