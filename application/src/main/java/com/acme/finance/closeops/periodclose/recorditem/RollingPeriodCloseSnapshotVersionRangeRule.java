package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingPeriodCloseSnapshotVersionRangeRule(int min, int max) implements RollingPeriodCloseSnapshotRule {
    @Override
    public List<String> check(RollingPeriodCloseSnapshot item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
