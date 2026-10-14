package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastRuleRequiredTitleRule(String message) implements AdaptiveForecastRuleRule {
    @Override
    public List<String> check(AdaptiveForecastRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
