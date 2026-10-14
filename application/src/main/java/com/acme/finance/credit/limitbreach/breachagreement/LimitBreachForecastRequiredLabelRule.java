package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachForecastRequiredLabelRule(String message) implements LimitBreachForecastRule {
    @Override
    public List<String> check(LimitBreachForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
