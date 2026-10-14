package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationAdjustmentCodePrefixRule(String prefix) implements ReconciliationAdjustmentRule {
    @Override
    public List<String> check(ReconciliationAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
