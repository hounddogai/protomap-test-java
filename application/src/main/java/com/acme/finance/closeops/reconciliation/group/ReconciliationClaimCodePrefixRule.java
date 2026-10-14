package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationClaimCodePrefixRule(String prefix) implements ReconciliationClaimRule {
    @Override
    public List<String> check(ReconciliationClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
