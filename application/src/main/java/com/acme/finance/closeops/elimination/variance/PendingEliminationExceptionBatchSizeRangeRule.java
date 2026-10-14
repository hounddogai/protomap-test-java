package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record PendingEliminationExceptionBatchSizeRangeRule(
        int min,
        int max) implements PendingEliminationExceptionRule {
    @Override
    public List<String> check(PendingEliminationException item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
