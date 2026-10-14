package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastReviewRequiredTitleRule(String message) implements PrimaryForecastReviewRule {
    @Override
    public List<String> check(PrimaryForecastReview item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
