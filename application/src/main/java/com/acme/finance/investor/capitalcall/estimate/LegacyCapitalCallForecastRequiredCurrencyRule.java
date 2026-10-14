package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallForecastRequiredCurrencyRule(String message) implements LegacyCapitalCallForecastRule {
    @Override
    public List<String> check(LegacyCapitalCallForecast item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
