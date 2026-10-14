package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastReviewActiveGuardRule(int limit) implements PrimaryForecastReviewRule {
    @Override
    public List<String> check(PrimaryForecastReview item) {
        if (item.isActive() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while active", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
