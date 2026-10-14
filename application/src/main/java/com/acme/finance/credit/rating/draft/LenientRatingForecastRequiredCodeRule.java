package com.acme.finance.credit.rating.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingForecastRequiredCodeRule(String message) implements LenientRatingForecastRule {
    @Override
    public List<String> check(LenientRatingForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
