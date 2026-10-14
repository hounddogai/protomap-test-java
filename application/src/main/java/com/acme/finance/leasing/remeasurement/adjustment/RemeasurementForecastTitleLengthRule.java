package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementForecastTitleLengthRule(int maxLength) implements RemeasurementForecastRule {
    @Override
    public List<String> check(RemeasurementForecast item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
