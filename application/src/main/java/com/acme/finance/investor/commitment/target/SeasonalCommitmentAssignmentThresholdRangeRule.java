package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentAssignmentThresholdRangeRule(
        double min,
        double max) implements SeasonalCommitmentAssignmentRule {
    @Override
    public List<String> check(SeasonalCommitmentAssignment item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
