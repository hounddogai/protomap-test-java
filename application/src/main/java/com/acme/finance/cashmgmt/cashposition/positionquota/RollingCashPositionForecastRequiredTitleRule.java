package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record RollingCashPositionForecastRequiredTitleRule(String message) implements RollingCashPositionForecastRule {
    @Override
    public List<String> check(RollingCashPositionForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
