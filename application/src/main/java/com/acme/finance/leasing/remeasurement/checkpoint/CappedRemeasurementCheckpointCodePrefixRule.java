package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedRemeasurementCheckpointCodePrefixRule(String prefix) implements CappedRemeasurementCheckpointRule {
    @Override
    public List<String> check(CappedRemeasurementCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
