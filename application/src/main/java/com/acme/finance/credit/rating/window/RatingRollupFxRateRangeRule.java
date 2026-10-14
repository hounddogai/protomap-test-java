package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingRollupFxRateRangeRule(double min, double max) implements RatingRollupRule {
    @Override
    public List<String> check(RatingRollup item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
