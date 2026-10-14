package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public record ForecastReviewRequiredLabelRule(String message) implements ForecastReviewRule {
    @Override
    public List<String> check(ForecastReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
