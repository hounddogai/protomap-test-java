package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultPolicyBreachForecastRequiredCodeRule(String message) implements DefaultPolicyBreachForecastRule {
    @Override
    public List<String> check(DefaultPolicyBreachForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
