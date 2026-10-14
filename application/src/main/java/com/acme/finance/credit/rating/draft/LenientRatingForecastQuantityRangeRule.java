package com.acme.finance.credit.rating.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingForecastQuantityRangeRule(int min, int max) implements LenientRatingForecastRule {
    @Override
    public List<String> check(LenientRatingForecast item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
