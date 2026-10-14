package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationForecastCodePrefixRule(String prefix) implements ValidationForecastRule {
    @Override
    public List<String> check(ValidationForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
