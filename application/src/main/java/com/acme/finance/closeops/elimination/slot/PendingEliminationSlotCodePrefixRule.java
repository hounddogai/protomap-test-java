package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingEliminationSlotCodePrefixRule(String prefix) implements PendingEliminationSlotRule {
    @Override
    public List<String> check(PendingEliminationSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
