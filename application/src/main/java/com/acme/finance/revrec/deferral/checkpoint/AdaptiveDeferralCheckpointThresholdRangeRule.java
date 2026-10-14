package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralCheckpointThresholdRangeRule(
        double min,
        double max) implements AdaptiveDeferralCheckpointRule {
    @Override
    public List<String> check(AdaptiveDeferralCheckpoint item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
