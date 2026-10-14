package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record NavForecastRequiredCurrencyRule(String message) implements NavForecastRule {
    @Override
    public List<String> check(NavForecast item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
