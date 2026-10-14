package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSnapshotCapacityRangeRule(int min, int max) implements GlobalSweepSnapshotRule {
    @Override
    public List<String> check(GlobalSweepSnapshot item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
