package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitSnapshotExposureRangeRule(double min, double max) implements SpendLimitSnapshotRule {
    @Override
    public List<String> check(SpendLimitSnapshot item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
