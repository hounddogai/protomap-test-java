package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record NavCycleBatchSizeRangeRule(int min, int max) implements NavCycleRule {
    @Override
    public List<String> check(NavCycle item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
