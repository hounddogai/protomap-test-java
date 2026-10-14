package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record WeightedTaxReturnForecastRequiredLabelRule(String message) implements WeightedTaxReturnForecastRule {
    @Override
    public List<String> check(WeightedTaxReturnForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
