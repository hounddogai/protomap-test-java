package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastRuleContactEmailLengthRule(int maxLength) implements AdaptiveForecastRuleRule {
    @Override
    public List<String> check(AdaptiveForecastRule item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
