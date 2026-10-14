package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSegmentThresholdRangeRule(double min, double max) implements CommitmentSegmentRule {
    @Override
    public List<String> check(CommitmentSegment item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
