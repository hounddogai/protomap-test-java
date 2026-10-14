package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantThresholdBatchSizeRangeRule(int min, int max) implements RollingCovenantThresholdRule {
    @Override
    public List<String> check(RollingCovenantThreshold item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
