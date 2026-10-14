package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBatchVisibleGuardRule(int limit) implements WeightedRemeasurementBatchRule {
    @Override
    public List<String> check(WeightedRemeasurementBatch item) {
        if (item.isVisible() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while visible", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
