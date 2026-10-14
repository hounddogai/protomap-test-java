package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;

public record CashPositionForecastRequiredCodeRule(String message) implements CashPositionForecastRule {
    @Override
    public List<String> check(CashPositionForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
