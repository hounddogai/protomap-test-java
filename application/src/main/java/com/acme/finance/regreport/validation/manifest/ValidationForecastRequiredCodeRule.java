package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationForecastRequiredCodeRule(String message) implements ValidationForecastRule {
    @Override
    public List<String> check(ValidationForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
