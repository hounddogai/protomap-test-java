package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReconciliationCheckpointNameLengthRule(
        int maxLength) implements SeasonalReconciliationCheckpointRule {
    @Override
    public List<String> check(SeasonalReconciliationCheckpoint item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
