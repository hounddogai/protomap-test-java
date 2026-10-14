package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnForecastCodePrefixRule(String prefix) implements TaxReturnForecastRule {
    @Override
    public List<String> check(TaxReturnForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
