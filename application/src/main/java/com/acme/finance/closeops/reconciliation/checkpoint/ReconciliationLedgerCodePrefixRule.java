package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationLedgerCodePrefixRule(String prefix) implements ReconciliationLedgerRule {
    @Override
    public List<String> check(ReconciliationLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
