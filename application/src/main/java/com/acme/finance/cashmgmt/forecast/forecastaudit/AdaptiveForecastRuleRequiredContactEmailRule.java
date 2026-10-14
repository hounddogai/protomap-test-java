package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastRuleRequiredContactEmailRule(String message) implements AdaptiveForecastRuleRule {
    @Override
    public List<String> check(AdaptiveForecastRule item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
