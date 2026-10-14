package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallForecastRequiredCodeRule(String message) implements CapitalCallForecastRule {
    @Override
    public List<String> check(CapitalCallForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
