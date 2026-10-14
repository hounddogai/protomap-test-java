package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedCommitmentBaselineCapacityRangeRule(int min, int max) implements WeightedCommitmentBaselineRule {
    @Override
    public List<String> check(WeightedCommitmentBaseline item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
