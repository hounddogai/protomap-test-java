package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationCheckpointExposureRangeRule(
        double min,
        double max) implements CappedEliminationCheckpointRule {
    @Override
    public List<String> check(CappedEliminationCheckpoint item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
