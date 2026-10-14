package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public record ForecastItemRequiredLabelRule(String message) implements ForecastItemRule {
    @Override
    public List<String> check(ForecastItem item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
