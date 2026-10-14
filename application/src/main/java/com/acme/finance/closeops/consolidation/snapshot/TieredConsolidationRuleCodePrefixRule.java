package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredConsolidationRuleCodePrefixRule(String prefix) implements TieredConsolidationRuleRule {
    @Override
    public List<String> check(TieredConsolidationRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
