package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepCheckpointCodePrefixRule(String prefix) implements SweepCheckpointRule {
    @Override
    public List<String> check(SweepCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
