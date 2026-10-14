package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachForecastRequiredOwnerIdRule(String message) implements PolicyBreachForecastRule {
    @Override
    public List<String> check(PolicyBreachForecast item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
