package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachForecastCodeLengthRule(int maxLength) implements PolicyBreachForecastRule {
    @Override
    public List<String> check(PolicyBreachForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
