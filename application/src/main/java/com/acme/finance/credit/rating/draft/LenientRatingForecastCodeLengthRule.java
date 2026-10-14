package com.acme.finance.credit.rating.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingForecastCodeLengthRule(int maxLength) implements LenientRatingForecastRule {
    @Override
    public List<String> check(LenientRatingForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
