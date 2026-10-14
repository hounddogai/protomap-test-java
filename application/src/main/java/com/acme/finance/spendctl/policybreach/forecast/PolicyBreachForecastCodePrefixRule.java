package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachForecastCodePrefixRule(String prefix) implements PolicyBreachForecastRule {
    @Override
    public List<String> check(PolicyBreachForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
