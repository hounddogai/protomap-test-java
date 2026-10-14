package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementRollupRateRangeRule(
        double min,
        double max) implements PendingRemeasurementRollupRule {
    @Override
    public List<String> check(PendingRemeasurementRollup item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
