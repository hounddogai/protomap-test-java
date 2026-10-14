package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public record ForecastRollupRequiredCurrencyRule(String message) implements ForecastRollupRule {
    @Override
    public List<String> check(ForecastRollup item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
