package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationSlotCodePrefixRule(String prefix) implements ReconciliationSlotRule {
    @Override
    public List<String> check(ReconciliationSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
