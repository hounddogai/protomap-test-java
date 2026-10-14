package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationSnapshotThresholdRangeRule(
        double min,
        double max) implements BatchedReconciliationSnapshotRule {
    @Override
    public List<String> check(BatchedReconciliationSnapshot item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
