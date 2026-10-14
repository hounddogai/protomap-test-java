package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultSpendLimitForecastCodePrefixRule(String prefix) implements DefaultSpendLimitForecastRule {
    @Override
    public List<String> check(DefaultSpendLimitForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
