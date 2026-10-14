package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitForecastRequiredCurrencyRule(String message) implements DefaultSpendLimitForecastRule {
    @Override
    public List<String> check(DefaultSpendLimitForecast item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
