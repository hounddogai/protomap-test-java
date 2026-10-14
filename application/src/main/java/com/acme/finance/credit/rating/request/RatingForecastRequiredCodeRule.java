package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record RatingForecastRequiredCodeRule(String message) implements RatingForecastRule {
    @Override
    public List<String> check(RatingForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
