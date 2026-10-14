package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastRequiredLabelRule(String message) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
