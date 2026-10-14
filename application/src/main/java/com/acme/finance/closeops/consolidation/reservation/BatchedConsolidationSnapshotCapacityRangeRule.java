package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record BatchedConsolidationSnapshotCapacityRangeRule(
        int min,
        int max) implements BatchedConsolidationSnapshotRule {
    @Override
    public List<String> check(BatchedConsolidationSnapshot item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
