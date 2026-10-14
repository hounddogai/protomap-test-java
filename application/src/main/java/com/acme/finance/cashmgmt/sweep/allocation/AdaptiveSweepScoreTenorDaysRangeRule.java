package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepScoreTenorDaysRangeRule(int min, int max) implements AdaptiveSweepScoreRule {
    @Override
    public List<String> check(AdaptiveSweepScore item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
