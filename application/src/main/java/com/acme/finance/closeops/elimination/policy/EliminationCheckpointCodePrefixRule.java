package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationCheckpointCodePrefixRule(String prefix) implements EliminationCheckpointRule {
    @Override
    public List<String> check(EliminationCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
