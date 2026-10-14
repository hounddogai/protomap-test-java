package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureForecastCodePrefixRule(String prefix) implements ExposureForecastRule {
    @Override
    public List<String> check(ExposureForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
