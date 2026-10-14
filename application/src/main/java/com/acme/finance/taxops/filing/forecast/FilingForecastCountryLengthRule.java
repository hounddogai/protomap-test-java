package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastCountryLengthRule(int maxLength) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
