package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationRollupCodePrefixRule(String prefix) implements ReconciliationRollupRule {
    @Override
    public List<String> check(ReconciliationRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
