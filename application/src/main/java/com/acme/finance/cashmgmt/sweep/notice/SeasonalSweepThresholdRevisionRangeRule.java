package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSweepThresholdRevisionRangeRule(int min, int max) implements SeasonalSweepThresholdRule {
    @Override
    public List<String> check(SeasonalSweepThreshold item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
