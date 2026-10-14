package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record RollingReconciliationSegmentThresholdRangeRule(
        double min,
        double max) implements RollingReconciliationSegmentRule {
    @Override
    public List<String> check(RollingReconciliationSegment item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
