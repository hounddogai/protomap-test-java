package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalReconciliationExceptionCodePrefixRule(
        String prefix) implements RegionalReconciliationExceptionRule {
    @Override
    public List<String> check(RegionalReconciliationException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
