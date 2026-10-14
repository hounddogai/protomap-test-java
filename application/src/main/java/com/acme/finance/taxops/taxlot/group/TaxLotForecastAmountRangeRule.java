package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record TaxLotForecastAmountRangeRule(double min, double max) implements TaxLotForecastRule {
    @Override
    public List<String> check(TaxLotForecast item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
