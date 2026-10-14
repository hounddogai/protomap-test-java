package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseScoreRatioRangeRule(double min, double max) implements AdaptivePeriodCloseScoreRule {
    @Override
    public List<String> check(AdaptivePeriodCloseScore item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
