package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultForecastReviewMarginRangeRule(double min, double max) implements DefaultForecastReviewRule {
    @Override
    public List<String> check(DefaultForecastReview item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
