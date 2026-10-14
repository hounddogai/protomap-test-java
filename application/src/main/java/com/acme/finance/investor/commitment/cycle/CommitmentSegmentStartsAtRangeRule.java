package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSegmentStartsAtRangeRule(int min, int max) implements CommitmentSegmentRule {
    @Override
    public List<String> check(CommitmentSegment item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
