package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryForecastReviewCodePrefixRule(String prefix) implements PrimaryForecastReviewRule {
    @Override
    public List<String> check(PrimaryForecastReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
