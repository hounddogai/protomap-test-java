package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientReconciliationSummaryCodePrefixRule(String prefix) implements LenientReconciliationSummaryRule {
    @Override
    public List<String> check(LenientReconciliationSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
