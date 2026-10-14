package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalEliminationScoreRateRangeRule(double min, double max) implements GlobalEliminationScoreRule {
    @Override
    public List<String> check(GlobalEliminationScore item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
