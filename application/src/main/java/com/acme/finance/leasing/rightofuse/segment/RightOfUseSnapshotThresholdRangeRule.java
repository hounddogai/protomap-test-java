package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSnapshotThresholdRangeRule(double min, double max) implements RightOfUseSnapshotRule {
    @Override
    public List<String> check(RightOfUseSnapshot item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
