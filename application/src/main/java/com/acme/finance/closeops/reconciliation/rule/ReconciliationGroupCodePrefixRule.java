package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationGroupCodePrefixRule(String prefix) implements ReconciliationGroupRule {
    @Override
    public List<String> check(ReconciliationGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
