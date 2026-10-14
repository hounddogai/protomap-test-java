package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record WeightedTaxReturnForecastTaxRateRangeRule(
        double min,
        double max) implements WeightedTaxReturnForecastRule {
    @Override
    public List<String> check(WeightedTaxReturnForecast item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
