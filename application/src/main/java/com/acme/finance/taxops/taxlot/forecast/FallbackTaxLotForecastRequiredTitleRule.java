package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotForecastRequiredTitleRule(String message) implements FallbackTaxLotForecastRule {
    @Override
    public List<String> check(FallbackTaxLotForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
