package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalRatingForecastRequiredUnitRule(String message) implements GlobalRatingForecastRule {
    @Override
    public List<String> check(GlobalRatingForecast item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
