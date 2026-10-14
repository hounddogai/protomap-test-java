package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultForecastReviewTitleLengthRule(int maxLength) implements DefaultForecastReviewRule {
    @Override
    public List<String> check(DefaultForecastReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
