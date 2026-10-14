package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ForecastTemplateRequiredExternalRefRule(String message) implements ForecastTemplateRule {
    @Override
    public List<String> check(ForecastTemplate item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
