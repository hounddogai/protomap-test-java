package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledCashPositionCheckpointCodePrefixRule(
        String prefix) implements ScheduledCashPositionCheckpointRule {
    @Override
    public List<String> check(ScheduledCashPositionCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
