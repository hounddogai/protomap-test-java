package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultForecastReviewRequiredExternalRefRule(String message) implements DefaultForecastReviewRule {
    @Override
    public List<String> check(DefaultForecastReview item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
