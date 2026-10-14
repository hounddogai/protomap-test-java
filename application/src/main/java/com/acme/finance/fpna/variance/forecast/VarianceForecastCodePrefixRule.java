package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VarianceForecastCodePrefixRule(String prefix) implements VarianceForecastRule {
    @Override
    public List<String> check(VarianceForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
