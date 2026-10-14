package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveForecastAdjustmentCodePrefixRule(String prefix) implements AdaptiveForecastAdjustmentRule {
    @Override
    public List<String> check(AdaptiveForecastAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
