package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitForecastCurrencyLengthRule(int maxLength) implements DefaultSpendLimitForecastRule {
    @Override
    public List<String> check(DefaultSpendLimitForecast item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
