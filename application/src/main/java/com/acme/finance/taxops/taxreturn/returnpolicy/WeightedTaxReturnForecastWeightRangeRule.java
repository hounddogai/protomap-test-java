package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record WeightedTaxReturnForecastWeightRangeRule(
        double min,
        double max) implements WeightedTaxReturnForecastRule {
    @Override
    public List<String> check(WeightedTaxReturnForecast item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
