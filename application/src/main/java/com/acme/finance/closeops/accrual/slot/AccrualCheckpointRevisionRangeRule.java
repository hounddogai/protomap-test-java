package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record AccrualCheckpointRevisionRangeRule(int min, int max) implements AccrualCheckpointRule {
    @Override
    public List<String> check(AccrualCheckpoint item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
