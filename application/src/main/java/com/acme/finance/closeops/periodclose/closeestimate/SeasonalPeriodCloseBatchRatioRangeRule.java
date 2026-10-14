package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseBatchRatioRangeRule(double min, double max) implements SeasonalPeriodCloseBatchRule {
    @Override
    public List<String> check(SeasonalPeriodCloseBatch item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
