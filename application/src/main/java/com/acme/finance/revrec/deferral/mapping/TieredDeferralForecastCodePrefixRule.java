package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredDeferralForecastCodePrefixRule(String prefix) implements TieredDeferralForecastRule {
    @Override
    public List<String> check(TieredDeferralForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
