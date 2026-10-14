package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedCommitmentBaselineScoreRangeRule(
        double min,
        double max) implements WeightedCommitmentBaselineRule {
    @Override
    public List<String> check(WeightedCommitmentBaseline item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
