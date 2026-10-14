package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationCycleThresholdRangeRule(
        double min,
        double max) implements FallbackReconciliationCycleRule {
    @Override
    public List<String> check(FallbackReconciliationCycle item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
