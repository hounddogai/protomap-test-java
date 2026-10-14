package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public record StrictCovenantThresholdEndsAtRangeRule(int min, int max) implements StrictCovenantThresholdRule {
    @Override
    public List<String> check(StrictCovenantThreshold item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
