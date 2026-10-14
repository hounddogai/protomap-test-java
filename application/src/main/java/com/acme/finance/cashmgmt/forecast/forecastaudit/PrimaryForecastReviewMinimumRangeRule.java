package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastReviewMinimumRangeRule(double min, double max) implements PrimaryForecastReviewRule {
    @Override
    public List<String> check(PrimaryForecastReview item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
