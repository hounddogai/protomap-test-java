package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record SweepCheckpointMinimumRangeRule(double min, double max) implements SweepCheckpointRule {
    @Override
    public List<String> check(SweepCheckpoint item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
