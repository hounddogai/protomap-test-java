package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public record EliminationScoreTenorDaysRangeRule(int min, int max) implements EliminationScoreRule {
    @Override
    public List<String> check(EliminationScore item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
