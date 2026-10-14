package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingPeriodCloseSnapshotExposureRangeRule(
        double min,
        double max) implements RollingPeriodCloseSnapshotRule {
    @Override
    public List<String> check(RollingPeriodCloseSnapshot item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
