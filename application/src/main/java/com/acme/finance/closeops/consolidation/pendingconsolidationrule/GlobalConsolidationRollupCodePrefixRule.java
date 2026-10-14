package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalConsolidationRollupCodePrefixRule(String prefix) implements GlobalConsolidationRollupRule {
    @Override
    public List<String> check(GlobalConsolidationRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
