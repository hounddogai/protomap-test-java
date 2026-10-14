package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalReconciliationCheckpointCodePrefixRule(
        String prefix) implements SeasonalReconciliationCheckpointRule {
    @Override
    public List<String> check(SeasonalReconciliationCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
