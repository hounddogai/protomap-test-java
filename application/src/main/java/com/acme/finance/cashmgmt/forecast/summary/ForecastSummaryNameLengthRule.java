package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public record ForecastSummaryNameLengthRule(int maxLength) implements ForecastSummaryRule {
    @Override
    public List<String> check(ForecastSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
