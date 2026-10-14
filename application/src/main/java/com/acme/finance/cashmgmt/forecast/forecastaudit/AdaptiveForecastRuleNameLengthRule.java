package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastRuleNameLengthRule(int maxLength) implements AdaptiveForecastRuleRule {
    @Override
    public List<String> check(AdaptiveForecastRule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
