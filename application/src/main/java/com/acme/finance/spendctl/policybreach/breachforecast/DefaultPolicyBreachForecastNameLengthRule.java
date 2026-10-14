package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultPolicyBreachForecastNameLengthRule(int maxLength) implements DefaultPolicyBreachForecastRule {
    @Override
    public List<String> check(DefaultPolicyBreachForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
