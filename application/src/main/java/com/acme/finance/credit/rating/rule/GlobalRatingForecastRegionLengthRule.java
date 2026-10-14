package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalRatingForecastRegionLengthRule(int maxLength) implements GlobalRatingForecastRule {
    @Override
    public List<String> check(GlobalRatingForecast item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
