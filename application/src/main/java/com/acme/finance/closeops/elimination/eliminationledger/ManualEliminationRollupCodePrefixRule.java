package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualEliminationRollupCodePrefixRule(String prefix) implements ManualEliminationRollupRule {
    @Override
    public List<String> check(ManualEliminationRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
