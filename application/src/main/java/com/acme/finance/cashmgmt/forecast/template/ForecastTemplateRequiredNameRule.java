package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ForecastTemplateRequiredNameRule(String message) implements ForecastTemplateRule {
    @Override
    public List<String> check(ForecastTemplate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
