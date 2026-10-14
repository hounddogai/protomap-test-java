package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationForecastRequiredNameRule(String message) implements ValidationForecastRule {
    @Override
    public List<String> check(ValidationForecast item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
