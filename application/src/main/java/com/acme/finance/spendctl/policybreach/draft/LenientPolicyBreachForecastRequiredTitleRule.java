package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachForecastRequiredTitleRule(String message) implements LenientPolicyBreachForecastRule {
    @Override
    public List<String> check(LenientPolicyBreachForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
