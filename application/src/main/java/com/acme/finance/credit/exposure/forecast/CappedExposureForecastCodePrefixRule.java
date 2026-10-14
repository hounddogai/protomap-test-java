package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedExposureForecastCodePrefixRule(String prefix) implements CappedExposureForecastRule {
    @Override
    public List<String> check(CappedExposureForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
