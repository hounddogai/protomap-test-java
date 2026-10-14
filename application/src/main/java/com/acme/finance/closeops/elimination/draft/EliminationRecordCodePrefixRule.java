package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationRecordCodePrefixRule(String prefix) implements EliminationRecordRule {
    @Override
    public List<String> check(EliminationRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
