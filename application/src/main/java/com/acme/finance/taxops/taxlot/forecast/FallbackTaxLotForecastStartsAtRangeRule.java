package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotForecastStartsAtRangeRule(int min, int max) implements FallbackTaxLotForecastRule {
    @Override
    public List<String> check(FallbackTaxLotForecast item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
