package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachForecastLabelLengthRule(int maxLength) implements LimitBreachForecastRule {
    @Override
    public List<String> check(LimitBreachForecast item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
