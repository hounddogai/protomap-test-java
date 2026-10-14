package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record RatingForecastRequiredFiscalPeriodRule(String message) implements RatingForecastRule {
    @Override
    public List<String> check(RatingForecast item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
