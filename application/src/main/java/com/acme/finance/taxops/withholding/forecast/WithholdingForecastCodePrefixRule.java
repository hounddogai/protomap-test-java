package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingForecastCodePrefixRule(String prefix) implements WithholdingForecastRule {
    @Override
    public List<String> check(WithholdingForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
