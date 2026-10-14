package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalReconciliationCycleCodePrefixRule(String prefix) implements GlobalReconciliationCycleRule {
    @Override
    public List<String> check(GlobalReconciliationCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
