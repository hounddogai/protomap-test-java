package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavThresholdSequenceRangeRule(int min, int max) implements WeightedNavThresholdRule {
    @Override
    public List<String> check(WeightedNavThreshold item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
