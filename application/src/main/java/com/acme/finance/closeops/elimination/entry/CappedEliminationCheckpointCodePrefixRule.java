package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedEliminationCheckpointCodePrefixRule(String prefix) implements CappedEliminationCheckpointRule {
    @Override
    public List<String> check(CappedEliminationCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
