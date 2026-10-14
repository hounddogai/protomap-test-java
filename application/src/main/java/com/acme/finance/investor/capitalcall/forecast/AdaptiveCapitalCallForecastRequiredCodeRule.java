package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallForecastRequiredCodeRule(String message) implements AdaptiveCapitalCallForecastRule {
    @Override
    public List<String> check(AdaptiveCapitalCallForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
